# SQLite Database Setup Instructions

## Adding SQLite JDBC Driver

To use SQLite with this application, you need to add the SQLite JDBC driver to your project.

### Option 1: Download and Add Manually

1. Download the SQLite JDBC driver from: https://github.com/xerial/sqlite-jdbc/releases
2. Download the latest version (e.g., `sqlite-jdbc-3.44.1.0.jar`)
3. Create a `lib` folder in your project root if it doesn't exist
4. Place the downloaded `.jar` file in the `lib` folder
5. In NetBeans:
   - Right-click on your project → Properties
   - Go to Libraries → Compile tab
   - Click "Add JAR/Folder"
   - Select the sqlite-jdbc jar file from the lib folder
   - Also add it to the Run tab

### Option 2: Using Maven (if converting to Maven project)

Add this dependency to your `pom.xml`:
```xml
<dependency>
    <groupId>org.xerial</groupId>
    <artifactId>sqlite-jdbc</artifactId>
    <version>3.44.1.0</version>
</dependency>
```

## Database Location

The database file `student_infoSys.db` will be created automatically in your project root directory the first time you run the application.

**Database File Path**: `D:\Khim David Delicano\GUI\GUI\student_infoSys.db`

## Database Configuration

The project uses a custom `config` class located in `src/config/config.java` that provides:
- **Database Connection**: Static `connectDB()` method for SQLite connections
- **CRUD Operations**: `addRecord()`, `updateRecord()`, `deleteRecord()`, `fetchRecords()`
- **Password Hashing**: SHA-256 hashing for secure password storage
- **Dynamic SQL**: Methods support dynamic value binding for flexible queries

## Viewing Database in SQLiteStudio

SQLiteStudio is a free, cross-platform database manager for SQLite databases. Here's how to view your database:

### Step 1: Download SQLiteStudio
1. Download SQLiteStudio from: https://sqlitestudio.pl/
2. Install and launch SQLiteStudio

### Step 2: Open Your Database
1. In SQLiteStudio, click **Database** → **Add a database** (or press `Ctrl+O`)
2. Click the green **+** button
3. Browse to your project root directory: `D:\Khim David Delicano\GUI\GUI\`
4. Select `student_infoSys.db` file
5. Click **OK** to add the database

### Step 3: View Data
1. Expand the database in the left panel
2. Click on the **users** table to view all registered users
3. You can browse, edit, and manage the data directly from SQLiteStudio

### Important Notes:
- **Close the database connection** in your Java application before opening it in SQLiteStudio to avoid lock conflicts
- If you get a "database is locked" error, make sure the Java application is fully closed
- You can also use SQLiteStudio to run SQL queries and manage your database structure

## Features

- **Automatic Table Creation**: The database and users table are created automatically on first run
- **User Registration**: Stores username, email, password, and creation timestamp
- **User Authentication**: Validates login credentials against the database
- **Duplicate Prevention**: Checks for existing usernames and emails before registration

## Database Schema

The `users` table has the following structure:
- `id` - INTEGER PRIMARY KEY AUTOINCREMENT
- `username` - TEXT NOT NULL UNIQUE
- `email` - TEXT NOT NULL UNIQUE
- `password` - TEXT NOT NULL (Stored as SHA-256 hash)
- `created_at` - DATETIME DEFAULT CURRENT_TIMESTAMP

## Security

**Password Hashing**: Passwords are automatically hashed using SHA-256 before being stored in the database. The `config.hashPassword()` method handles this securely.

## Using the Config Class

The `config` class provides convenient methods for database operations:

```java
config db = new config();

// Add a record
db.addRecord("INSERT INTO users (username, email, password) VALUES (?, ?, ?)", 
             "john", "john@email.com", "hashedPassword");

// Update a record
db.updateRecord("UPDATE users SET email = ? WHERE username = ?", 
                "newemail@email.com", "john");

// Delete a record
db.deleteRecord("DELETE FROM users WHERE username = ?", "john");

// Fetch records
List<Map<String, Object>> users = db.fetchRecords("SELECT * FROM users WHERE username = ?", "john");

// Hash a password
String hashed = db.hashPassword("plainPassword");
```
