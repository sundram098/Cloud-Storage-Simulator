package managers;

import models.FileMetadata;
import java.io.*;
import java.nio.file.*;
import java.util.*;

/**
 * FileManager handles file upload, download, delete, and list operations
 */
public class FileManager {
    private static final String STORAGE_DIR = "cloud_storage/";
    private static final String METADATA_FILE = "data/file_metadata.dat";
    private Map<String, List<FileMetadata>> userFiles; // username -> list of files
    
    public FileManager() {
        userFiles = new HashMap<>();
        loadMetadata();
        createStorageDirectory();
    }
    
    /**
     * Create storage directory if it doesn't exist
     */
    private void createStorageDirectory() {
        File dir = new File(STORAGE_DIR);
        if (!dir.exists()) {
            dir.mkdirs();
        }
    }
    
    /**
     * Upload a file to cloud storage
     */
    public boolean uploadFile(File sourceFile, String username) {
        if (sourceFile == null || !sourceFile.exists() || !sourceFile.isFile()) {
            return false;
        }
        
        try {
            // Create user-specific directory
            String userDir = STORAGE_DIR + username + "/";
            File userDirectory = new File(userDir);
            if (!userDirectory.exists()) {
                userDirectory.mkdirs();
            }
            
            // Generate unique filename to avoid conflicts
            String timestamp = String.valueOf(System.currentTimeMillis());
            String fileName = sourceFile.getName();
            String storedFileName = timestamp + "_" + fileName;
            String storedPath = userDir + storedFileName;
            
            // Copy file to storage
            Files.copy(sourceFile.toPath(), Paths.get(storedPath), StandardCopyOption.REPLACE_EXISTING);
            
            // Create metadata
            FileMetadata metadata = new FileMetadata(
                fileName,
                sourceFile.getAbsolutePath(),
                storedPath,
                sourceFile.length(),
                username
            );
            
            // Add to user's file list
            userFiles.computeIfAbsent(username, k -> new ArrayList<>()).add(metadata);
            
            // Save metadata
            saveMetadata();
            
            return true;
        } catch (IOException e) {
            System.err.println("Error uploading file: " + e.getMessage());
            return false;
        }
    }
    
    /**
     * Download a file from cloud storage
     */
    public boolean downloadFile(FileMetadata metadata, String destinationPath) {
        if (metadata == null || destinationPath == null) {
            return false;
        }
        
        try {
            File sourceFile = new File(metadata.getStoredPath());
            if (!sourceFile.exists()) {
                return false;
            }
            
            File destFile = new File(destinationPath);
            Files.copy(sourceFile.toPath(), destFile.toPath(), StandardCopyOption.REPLACE_EXISTING);
            
            return true;
        } catch (IOException e) {
            System.err.println("Error downloading file: " + e.getMessage());
            return false;
        }
    }
    
    /**
     * Delete a file from cloud storage
     */
    public boolean deleteFile(FileMetadata metadata, String username) {
        if (metadata == null || username == null) {
            return false;
        }
        
        try {
            // Delete physical file
            File file = new File(metadata.getStoredPath());
            if (file.exists()) {
                file.delete();
            }
            
            // Remove from metadata
            List<FileMetadata> files = userFiles.get(username);
            if (files != null) {
                files.remove(metadata);
                saveMetadata();
            }
            
            return true;
        } catch (Exception e) {
            System.err.println("Error deleting file: " + e.getMessage());
            return false;
        }
    }
    
    /**
     * Get all files for a user
     */
    public List<FileMetadata> getUserFiles(String username) {
        return userFiles.getOrDefault(username, new ArrayList<>());
    }
    
    /**
     * Get total storage used by a user (in bytes)
     */
    public long getUserStorageUsed(String username) {
        List<FileMetadata> files = getUserFiles(username);
        return files.stream().mapToLong(FileMetadata::getFileSize).sum();
    }
    
    /**
     * Get formatted storage size
     */
    public String getFormattedStorageSize(long bytes) {
        if (bytes < 1024) {
            return bytes + " B";
        } else if (bytes < 1024 * 1024) {
            return String.format("%.2f KB", bytes / 1024.0);
        } else if (bytes < 1024 * 1024 * 1024) {
            return String.format("%.2f MB", bytes / (1024.0 * 1024.0));
        } else {
            return String.format("%.2f GB", bytes / (1024.0 * 1024.0 * 1024.0));
        }
    }
    
    /**
     * Save metadata to file
     */
    private void saveMetadata() {
        try {
            File file = new File(METADATA_FILE);
            file.getParentFile().mkdirs();
            
            try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(file))) {
                oos.writeObject(userFiles);
            }
        } catch (IOException e) {
            System.err.println("Error saving metadata: " + e.getMessage());
        }
    }
    
    /**
     * Load metadata from file
     */
    @SuppressWarnings("unchecked")
    private void loadMetadata() {
        File file = new File(METADATA_FILE);
        if (file.exists()) {
            try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(file))) {
                userFiles = (Map<String, List<FileMetadata>>) ois.readObject();
            } catch (IOException | ClassNotFoundException e) {
                System.err.println("Error loading metadata: " + e.getMessage());
                userFiles = new HashMap<>();
            }
        }
    }
}
