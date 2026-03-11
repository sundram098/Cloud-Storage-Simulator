package models;

import java.io.Serializable;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

/**
 * FileMetadata class representing a file in the cloud storage
 */
public class FileMetadata implements Serializable {
    private static final long serialVersionUID = 1L;
    
    private String fileName;
    private String originalPath;
    private String storedPath;
    private long fileSize;
    private String uploadDate;
    private String owner;
    
    public FileMetadata(String fileName, String originalPath, String storedPath, long fileSize, String owner) {
        this.fileName = fileName;
        this.originalPath = originalPath;
        this.storedPath = storedPath;
        this.fileSize = fileSize;
        this.owner = owner;
        this.uploadDate = LocalDateTime.now()
            .format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"));
    }
    
    // Getters
    public String getFileName() {
        return fileName;
    }
    
    public String getOriginalPath() {
        return originalPath;
    }
    
    public String getStoredPath() {
        return storedPath;
    }
    
    public long getFileSize() {
        return fileSize;
    }
    
    public String getFileSizeFormatted() {
        if (fileSize < 1024) {
            return fileSize + " B";
        } else if (fileSize < 1024 * 1024) {
            return String.format("%.2f KB", fileSize / 1024.0);
        } else {
            return String.format("%.2f MB", fileSize / (1024.0 * 1024.0));
        }
    }
    
    public String getUploadDate() {
        return uploadDate;
    }
    
    public String getOwner() {
        return owner;
    }
    
    @Override
    public String toString() {
        return fileName + " (" + getFileSizeFormatted() + ") - " + uploadDate;
    }
}
