# Cloud Storage Simulation - Quick Start Guide

## 🚀 Quick Start

### Option 1: Using Batch File (Easiest)
1. Double-click `run.bat`
2. The application will compile and run automatically

### Option 2: Using Command Line
1. Open PowerShell or Command Prompt
2. Navigate to the project folder:
   ```
   cd "e:\Sambhav Java"
   ```
3. Run the batch file:
   ```
   .\run.bat
   ```

### Option 3: Manual Compilation
1. Open PowerShell/CMD
2. Compile:
   ```
   cd "e:\Sambhav Java\src"
   javac CloudSimulationApp.java models/*.java managers/*.java gui/*.java
   ```
3. Run:
   ```
   java CloudSimulationApp
   ```

## 📋 Application Features

### 1. Registration Screen
- **Username**: Choose a unique username
- **Email**: Enter your email address
- **Password**: Minimum 4 characters
- Click "Register" to create account

### 2. Login Screen
- Enter your username and password
- Click "Login" to access your cloud storage

### 3. Dashboard Features
- **Upload File** (📤): Upload any file from your computer
- **Download** (📥): Download selected file to your computer
- **Delete** (🗑): Remove selected file from storage
- **Refresh** (🔄): Update the file list

### 4. Storage Information
- View total storage used
- See file sizes in human-readable format
- Track upload dates for all files

## 🎯 User Guide

### Registering a New Account
1. Launch the application
2. Click "Don't have an account? Register here"
3. Fill in:
   - Username (unique)
   - Email
   - Password (at least 4 characters)
4. Click "Register"
5. You'll be redirected to login screen

### Logging In
1. Enter your username
2. Enter your password
3. Click "Login" or press Enter

### Uploading Files
1. Click "📤 Upload File" button
2. Browse and select a file
3. Click "Open"
4. File will appear in your file list

### Downloading Files
1. Select a file from the table
2. Click "📥 Download"
3. Choose save location
4. Click "Save"

### Deleting Files
1. Select a file from the table
2. Click "🗑 Delete"
3. Confirm deletion

### Logging Out
1. Click "Logout" button (top-right)
2. Confirm logout
3. You'll return to login screen

## 📁 Project Structure

```
e:\Sambhav Java\
├── src/                           # Source code
│   ├── CloudSimulationApp.java   # Main application
│   ├── models/                   # Data models
│   ├── managers/                 # Business logic
│   └── gui/                      # User interface
├── data/                         # User data (auto-created)
├── cloud_storage/                # File storage (auto-created)
├── run.bat                       # Quick run script
├── compile.bat                   # Compile only script
└── README.md                     # Documentation

```

## 🔧 Troubleshooting

### Application won't compile
- Ensure JDK is installed: `java -version`
- Check that you're in the correct directory
- Verify all source files are present

### Can't see uploaded files
- Click "🔄 Refresh" button
- Check that upload was successful (success message shown)

### Login fails
- Verify username and password are correct
- Ensure you registered first
- Username is case-sensitive

### Files not found after upload
- Files are stored in `cloud_storage/<username>/`
- Check the directory exists
- Metadata is in `data/file_metadata.dat`

## 💡 Tips

1. **Storage Location**: All files are stored locally in `cloud_storage/` folder
2. **User Data**: User credentials stored in `data/users.dat`
3. **File Organization**: Each user has a separate folder
4. **Backup**: Regularly backup `data/` and `cloud_storage/` folders
5. **Large Files**: Application handles files of any size (limited by disk space)

## 🎨 Color Code

- **Blue Buttons**: Primary actions (Login, Download)
- **Green Buttons**: Positive actions (Register, Upload)
- **Red Buttons**: Destructive actions (Delete, Logout)
- **Gray Buttons**: Utility actions (Refresh)

## 📊 System Requirements

- **Java**: JDK 8 or higher
- **OS**: Windows, Linux, or Mac
- **Memory**: 256 MB RAM minimum
- **Disk**: Depends on files you upload

## ⚠️ Important Notes

1. This is a simulation - files are stored locally, not in actual cloud
2. Password storage is basic - for educational purposes only
3. No network connection required
4. All data persists between sessions
5. Delete `data/` folder to reset all users and files

## 🎓 For College Presentation

### Key Points to Highlight:
1. **User Authentication**: Secure login/register system
2. **File Management**: Upload, download, delete operations
3. **Data Persistence**: Files and user data saved locally
4. **GUI Design**: Modern, user-friendly interface
5. **Object-Oriented**: Clean MVC-like architecture

### Demo Flow:
1. Show registration process
2. Login with created account
3. Upload a sample file
4. Show file in dashboard
5. Download the file to different location
6. Delete a file
7. Show storage tracking
8. Logout and login again to show persistence

## 📝 Credits

**Project**: Cloud Storage Simulation  
**Purpose**: College Project  
**Technology**: Java, Swing  
**Author**: Sambhav
