# Cloud Storage Simulation - Technical Documentation

## System Architecture

### Layer Architecture
```
┌─────────────────────────────────────┐
│     Presentation Layer (GUI)        │
│  - LoginFrame                       │
│  - MainDashboard                    │
└─────────────────────────────────────┘
                 ↓
┌─────────────────────────────────────┐
│     Business Logic Layer            │
│  - UserManager                      │
│  - FileManager                      │
└─────────────────────────────────────┘
                 ↓
┌─────────────────────────────────────┐
│     Data Layer                      │
│  - User Model                       │
│  - FileMetadata Model               │
└─────────────────────────────────────┘
                 ↓
┌─────────────────────────────────────┐
│     Storage Layer                   │
│  - Serialized Objects               │
│  - File System                      │
└─────────────────────────────────────┘
```

## Class Descriptions

### 1. CloudSimulationApp.java
**Purpose**: Main entry point of the application

**Key Methods**:
- `main(String[] args)`: Initializes UserManager and shows LoginFrame

**Features**:
- Sets system look and feel
- Creates application on Event Dispatch Thread (EDT)

---

### 2. User.java (Model)
**Purpose**: Represents a user in the system

**Attributes**:
- `username`: Unique user identifier
- `password`: User's password (plain text - for demo only)
- `email`: User's email address
- `registrationDate`: When user registered
- `userId`: Unique ID generated from username + timestamp

**Key Methods**:
- `generateUserId()`: Creates unique user ID
- Getters and setters for all attributes

**Design Pattern**: Java Bean pattern with Serializable

---

### 3. FileMetadata.java (Model)
**Purpose**: Stores metadata about uploaded files

**Attributes**:
- `fileName`: Original file name
- `originalPath`: Source path on user's system
- `storedPath`: Path in cloud storage
- `fileSize`: Size in bytes
- `uploadDate`: When file was uploaded
- `owner`: Username of file owner

**Key Methods**:
- `getFileSizeFormatted()`: Converts bytes to KB/MB/GB
- `toString()`: Displays file info in table

---

### 4. UserManager.java
**Purpose**: Handles all user-related operations

**Attributes**:
- `users`: HashMap storing username → User mappings
- `currentUser`: Currently logged-in user
- `USERS_FILE`: Path to serialized user data

**Key Methods**:
```java
boolean registerUser(String username, String password, String email)
```
- Validates input
- Checks for duplicate username
- Creates new User object
- Saves to file

```java
boolean loginUser(String username, String password)
```
- Validates credentials
- Sets current user if successful

```java
void logoutUser()
```
- Clears current user session

**Persistence**:
- `saveUsers()`: Serializes HashMap to file
- `loadUsers()`: Deserializes HashMap from file

---

### 5. FileManager.java
**Purpose**: Handles all file operations

**Attributes**:
- `userFiles`: HashMap storing username → List<FileMetadata>
- `STORAGE_DIR`: Base directory for file storage
- `METADATA_FILE`: Path to file metadata

**Key Methods**:

```java
boolean uploadFile(File sourceFile, String username)
```
1. Creates user directory if needed
2. Generates unique filename with timestamp
3. Copies file to storage
4. Creates FileMetadata object
5. Updates metadata map
6. Saves metadata

```java
boolean downloadFile(FileMetadata metadata, String destinationPath)
```
1. Validates file exists
2. Copies from storage to destination
3. Preserves original filename

```java
boolean deleteFile(FileMetadata metadata, String username)
```
1. Deletes physical file
2. Removes from metadata
3. Saves updated metadata

```java
List<FileMetadata> getUserFiles(String username)
```
- Returns list of user's files
- Used to populate table

```java
long getUserStorageUsed(String username)
```
- Calculates total bytes used
- Sums all file sizes

**Storage Organization**:
```
cloud_storage/
├── user1/
│   ├── 1635789012345_document.pdf
│   └── 1635789098765_image.jpg
└── user2/
    └── 1635789123456_video.mp4
```

---

### 6. LoginFrame.java (GUI)
**Purpose**: Login and registration interface

**Components**:
- `CardLayout`: Switches between login/register panels
- `JTextField`: Username and email input
- `JPasswordField`: Password input
- `JButton`: Login, register, switch buttons
- `JLabel`: Title and status messages

**Key Methods**:

```java
handleLogin()
```
1. Validates input fields
2. Calls UserManager.loginUser()
3. Opens MainDashboard on success
4. Shows error message on failure

```java
handleRegister(...)
```
1. Validates all fields
2. Checks password length
3. Calls UserManager.registerUser()
4. Switches to login screen on success

**UI Features**:
- Color-coded panels (blue for login, green for register)
- Real-time validation feedback
- Smooth panel transitions
- Enter key support

---

### 7. MainDashboard.java (GUI)
**Purpose**: Main file management interface

**Components**:
- `JTable`: Displays file list
- `DefaultTableModel`: Table data model
- `JButton`: Upload, download, delete, refresh, logout
- `JLabel`: User info and storage usage
- `JFileChooser`: File selection dialogs

**Layout Structure**:
```
┌─────────────────────────────────────────┐
│  Top Panel (User Info + Logout)        │
├─────────────────────────────────────────┤
│                                         │
│  Center Panel (File Table)             │
│  - File Name                            │
│  - Size                                 │
│  - Upload Date                          │
│                                         │
├─────────────────────────────────────────┤
│  Bottom Panel (Action Buttons)          │
│  [Upload] [Download] [Delete] [Refresh] │
└─────────────────────────────────────────┘
```

**Key Methods**:

```java
handleUpload()
```
1. Shows JFileChooser
2. Gets selected file
3. Calls FileManager.uploadFile()
4. Refreshes file list
5. Shows success/error dialog

```java
handleDownload()
```
1. Gets selected row from table
2. Shows save dialog
3. Calls FileManager.downloadFile()
4. Shows confirmation

```java
handleDelete()
```
1. Gets selected file
2. Shows confirmation dialog
3. Calls FileManager.deleteFile()
4. Refreshes list

```java
refreshFileList()
```
1. Clears table
2. Gets user's files from FileManager
3. Populates table with file data
4. Updates storage label

**UI Features**:
- Three-column table with auto-sizing
- Color-coded buttons with emojis
- Real-time storage tracking
- Confirmation dialogs for destructive actions

---

## Data Flow

### Registration Flow
```
User Input → LoginFrame.handleRegister()
    → UserManager.registerUser()
    → Create User object
    → Add to HashMap
    → Serialize to file
    → Switch to login panel
```

### Login Flow
```
User Input → LoginFrame.handleLogin()
    → UserManager.loginUser()
    → Validate credentials
    → Set currentUser
    → Open MainDashboard
    → Close LoginFrame
```

### Upload Flow
```
Select File → MainDashboard.handleUpload()
    → FileManager.uploadFile()
    → Create user directory
    → Copy file to storage
    → Create FileMetadata
    → Update metadata map
    → Serialize metadata
    → Refresh table
```

### Download Flow
```
Select Row → MainDashboard.handleDownload()
    → Get FileMetadata
    → Choose destination
    → FileManager.downloadFile()
    → Copy from storage
    → Show confirmation
```

## File Formats

### users.dat Structure
```
HashMap<String, User>
├── "user1" → User("user1", "pass1", "email1")
├── "user2" → User("user2", "pass2", "email2")
└── ...
```

### file_metadata.dat Structure
```
HashMap<String, List<FileMetadata>>
├── "user1" → [FileMetadata1, FileMetadata2, ...]
├── "user2" → [FileMetadata3, FileMetadata4, ...]
└── ...
```

## Security Considerations

### Current Implementation
- ⚠️ Plain text password storage
- ⚠️ No encryption
- ⚠️ Basic validation only

### Recommended Improvements
1. **Password Hashing**: Use BCrypt or PBKDF2
2. **Encryption**: AES encryption for files
3. **Input Validation**: Prevent SQL injection (if DB added)
4. **Session Management**: Token-based authentication
5. **File Access Control**: Verify ownership before operations

## Error Handling

### User Registration
- Empty username/password/email → Error message
- Password < 4 chars → "Password too short"
- Duplicate username → "Username exists"

### File Operations
- No file selected → Warning dialog
- Upload failure → Error dialog
- Download failure → Error dialog
- Delete confirmation → Confirmation dialog

### Data Persistence
- IOException during save → Console error (app continues)
- File not found → Creates new file
- Corrupted data → Reinitializes empty HashMap

## Performance Optimizations

### Current Implementation
- Files loaded on-demand
- Metadata cached in memory
- Serialization for persistence

### Potential Improvements
1. **Lazy Loading**: Load metadata only when needed
2. **Database**: Use SQLite for better performance
3. **Chunked Uploads**: For large files
4. **Compression**: Compress files before storage
5. **Indexing**: Fast file search

## Testing Scenarios

### Unit Tests
1. User registration with valid data
2. User registration with duplicate username
3. Login with correct credentials
4. Login with wrong password
5. File upload
6. File download
7. File deletion
8. Storage calculation

### Integration Tests
1. Register → Login → Upload → Download → Delete
2. Multiple users with separate files
3. Large file uploads (100MB+)
4. Concurrent operations

## Future Enhancements

### Phase 2
- [ ] Password encryption (BCrypt)
- [ ] File sharing between users
- [ ] File preview for images/PDFs
- [ ] Search and filter files
- [ ] Folder/directory support

### Phase 3
- [ ] Database integration (SQLite/MySQL)
- [ ] Multi-threaded file operations
- [ ] Progress bars for large files
- [ ] File versioning
- [ ] Trash/recycle bin

### Phase 4
- [ ] Network functionality (actual cloud)
- [ ] Web interface
- [ ] Mobile app
- [ ] Real-time synchronization
- [ ] Collaborative editing

## Build Instructions

### Manual Build
```bash
cd "e:\Sambhav Java\src"
javac -d ../bin CloudSimulationApp.java models/*.java managers/*.java gui/*.java
cd ../bin
java CloudSimulationApp
```

### JAR Creation
```bash
cd "e:\Sambhav Java\src"
javac CloudSimulationApp.java models/*.java managers/*.java gui/*.java
cd ..
jar cvfe CloudStorage.jar CloudSimulationApp -C src .
java -jar CloudStorage.jar
```

## Maintenance

### Backup Data
```bash
# Backup user data
copy data\users.dat data\users.dat.backup

# Backup file metadata
copy data\file_metadata.dat data\file_metadata.dat.backup

# Backup all files
xcopy cloud_storage cloud_storage_backup /E /I
```

### Reset Application
```bash
# Delete all data (users will need to re-register)
rmdir /S /Q data
rmdir /S /Q cloud_storage
```

## Conclusion

This cloud storage simulation demonstrates:
- Object-oriented programming in Java
- GUI development with Swing
- File I/O operations
- Data persistence with serialization
- User authentication
- MVC-like architecture

Perfect for college project demonstration!
