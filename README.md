# Cloud Storage Simulation - College Project

A Java-based cloud storage simulation application similar to Google Drive, featuring user authentication and local file storage.

## Features

- **User Authentication**
  - User registration with username, email, and password
  - Secure login system
  - Session management

- **File Management**
  - Upload files to cloud storage
  - Download files from cloud storage
  - Delete files
  - View all uploaded files in a table
  - Track storage usage

- **GUI Interface**
  - Modern Swing-based graphical interface
  - Login/Register screens
  - Main dashboard for file operations
  - User-friendly design with color-coded buttons

- **Local Storage**
  - All files stored locally in `cloud_storage/` directory
  - User data stored in `data/` directory
  - Separate storage for each user

## Project Structure

```
Sambhav Java/
├── src/
│   ├── CloudSimulationApp.java      # Main entry point
│   ├── models/
│   │   ├── User.java                # User model
│   │   └── FileMetadata.java        # File metadata model
│   ├── managers/
│   │   ├── UserManager.java         # User management
│   │   └── FileManager.java         # File management
│   └── gui/
│       ├── LoginFrame.java          # Login/Register GUI
│       └── MainDashboard.java       # Main dashboard GUI
├── data/                            # User and metadata storage
└── cloud_storage/                   # File storage directory
```

## How to Run

### Prerequisites
- Java Development Kit (JDK) 8 or higher
- Windows/Linux/Mac OS

### Compilation and Execution

1. **Compile all Java files:**
```bash
cd "e:\Sambhav Java\src"
javac CloudSimulationApp.java models/*.java managers/*.java gui/*.java
```

2. **Run the application:**
```bash
java CloudSimulationApp
```

### Using PowerShell (Windows)
```powershell
cd "e:\Sambhav Java\src"
javac CloudSimulationApp.java models/*.java managers/*.java gui/*.java
java CloudSimulationApp
```

## Usage Guide

1. **First Time Setup:**
   - Run the application
   - Click "Don't have an account? Register here"
   - Fill in username, email, and password (minimum 4 characters)
   - Click "Register"

2. **Login:**
   - Enter your username and password
   - Click "Login"

3. **Upload Files:**
   - Click "📤 Upload File" button
   - Select a file from your computer
   - File will be uploaded to your cloud storage

4. **Download Files:**
   - Select a file from the table
   - Click "📥 Download" button
   - Choose where to save the file

5. **Delete Files:**
   - Select a file from the table
   - Click "🗑 Delete" button
   - Confirm deletion

6. **Logout:**
   - Click "Logout" button in the top-right corner

## Features Detail

### Security
- Passwords are stored (Note: In production, use proper encryption)
- Each user has isolated storage
- Session-based authentication

### Storage Management
- Real-time storage usage tracking
- File size displayed in human-readable format (B, KB, MB, GB)
- Files organized by username

### User Interface
- Clean and modern design
- Color-coded buttons for different actions
- Real-time updates of file list
- Responsive table view

## Technical Details

- **Language:** Java
- **GUI Framework:** Swing
- **Storage:** File-based (Serialization)
- **Architecture:** MVC-like pattern

## Data Storage

- **User Data:** Stored in `data/users.dat` (serialized HashMap)
- **File Metadata:** Stored in `data/file_metadata.dat` (serialized HashMap)
- **Actual Files:** Stored in `cloud_storage/<username>/` directories

## Future Enhancements

- Password encryption
- File sharing between users
- File preview functionality
- Search and filter files
- File categories/folders
- Database integration
- Cloud deployment

## Author

Sambhav - College Project

## License

This is a college project for educational purposes.
