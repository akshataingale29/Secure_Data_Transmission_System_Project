import java.io.File;
import java.sql.*;
import java.util.HashMap;
import java.util.Map;

public class DatabaseHandler {
    private static final String DB_URL = "jdbc:sqlite:" + System.getProperty("user.dir") + File.separator + "sqlite3.db";
    private static Connection connection = null;
    
    // Temporary in-memory user storage (fallback only)
    private static Map<String, UserData> inMemoryUsers = new HashMap<>();
    private static boolean useSQLite = false;
    
    static class UserData {
        String userNo;
        String username;
        String password;
        
        UserData(String userNo, String username, String password) {
            this.userNo = userNo;
            this.username = username;
            this.password = password;
        }
    }
    
    // Initialize the database
    public static void initializeDatabase() {
        try {
            // Check if the SQLite JDBC driver JAR exists
            File sqliteDriverFile = new File("lib/sqlite-jdbc-3.43.0.0.jar");
            if (!sqliteDriverFile.exists()) {
                System.out.println("SQLite JDBC driver not found in lib folder.");
                System.out.println("Please make sure sqlite-jdbc-3.43.0.0.jar is in the lib folder.");
                initializeInMemoryStorage();
                return;
            }
            
            // Try to load the SQLite JDBC driver
            Class.forName("org.sqlite.JDBC");
            
            // Create connection
            connection = DriverManager.getConnection(DB_URL);
            useSQLite = true;
            
            // Create users table if it doesn't exist
            Statement statement = connection.createStatement();
            statement.execute(
                "CREATE TABLE IF NOT EXISTS users (" +
                "user_id INTEGER PRIMARY KEY AUTOINCREMENT, " +
                "user_no TEXT UNIQUE, " +
                "username TEXT UNIQUE, " +
                "password TEXT NOT NULL)"
            );
            
            // Create a default admin user if doesn't exist
            PreparedStatement checkAdminStmt = connection.prepareStatement(
                "SELECT COUNT(*) FROM users WHERE username = ?"
            );
            checkAdminStmt.setString(1, "admin");
            ResultSet rs = checkAdminStmt.executeQuery();
            rs.next();
            if (rs.getInt(1) == 0) {
                PreparedStatement insertAdminStmt = connection.prepareStatement(
                    "INSERT INTO users (user_no, username, password) VALUES (?, ?, ?)"
                );
                insertAdminStmt.setString(1, "1");
                insertAdminStmt.setString(2, "admin");
                insertAdminStmt.setString(3, "admin123");
                insertAdminStmt.executeUpdate();
                System.out.println("Default admin user created in SQLite database.");
            }
            
            System.out.println("SQLite database (sqlite3.db) initialized successfully.");
        } catch (ClassNotFoundException e) {
            System.out.println("SQLite JDBC driver found but couldn't be loaded. Using in-memory storage.");
            System.out.println("Error: " + e.getMessage());
            initializeInMemoryStorage();
        } catch (SQLException e) {
            System.err.println("Database initialization error: " + e.getMessage());
            System.out.println("Falling back to in-memory storage.");
            initializeInMemoryStorage();
        }
    }
    
    private static void initializeInMemoryStorage() {
        useSQLite = false;
        // Add default admin user
        inMemoryUsers.put("admin", new UserData("1", "admin", "admin123"));
        System.out.println("In-memory storage initialized with default admin user (admin/admin123).");
    }
    
    // Get database connection
    public static Connection getConnection() throws SQLException {
        if (!useSQLite) {
            throw new SQLException("SQLite not available");
        }
        
        if (connection == null || connection.isClosed()) {
            try {
                Class.forName("org.sqlite.JDBC");
                connection = DriverManager.getConnection(DB_URL);
            } catch (ClassNotFoundException e) {
                System.err.println("SQLite JDBC driver not found: " + e.getMessage());
                throw new SQLException("Driver not found", e);
            }
        }
        return connection;
    }
    
    // Register a new user
    public static boolean registerUser(String userNo, String username, String password) {
        if (useSQLite) {
            return registerUserSQLite(userNo, username, password);
        } else {
            return registerUserInMemory(userNo, username, password);
        }
    }
    
    private static boolean registerUserSQLite(String userNo, String username, String password) {
        try {
            // Check if user already exists
            PreparedStatement checkStmt = getConnection().prepareStatement(
                "SELECT COUNT(*) FROM users WHERE username = ? OR user_no = ?"
            );
            checkStmt.setString(1, username);
            checkStmt.setString(2, userNo);
            ResultSet rs = checkStmt.executeQuery();
            rs.next();
            if (rs.getInt(1) > 0) {
                return false; // User already exists
            }
            
            // Insert new user
            PreparedStatement insertStmt = getConnection().prepareStatement(
                "INSERT INTO users (user_no, username, password) VALUES (?, ?, ?)"
            );
            insertStmt.setString(1, userNo);
            insertStmt.setString(2, username);
            insertStmt.setString(3, password); // In a real app, use password hashing
            
            int rowsAffected = insertStmt.executeUpdate();
            return rowsAffected > 0;
        } catch (SQLException e) {
            System.err.println("Error registering user: " + e.getMessage());
            return false;
        }
    }
    
    private static boolean registerUserInMemory(String userNo, String username, String password) {
        // Check if user already exists
        for (UserData user : inMemoryUsers.values()) {
            if (user.username.equals(username) || user.userNo.equals(userNo)) {
                return false; // User already exists
            }
        }
        
        // Add new user
        inMemoryUsers.put(username, new UserData(userNo, username, password));
        System.out.println("User registered: " + username);
        return true;
    }
    
    // Authenticate user login
    public static boolean authenticateUser(String username, String password) {
        if (useSQLite) {
            return authenticateUserSQLite(username, password);
        } else {
            return authenticateUserInMemory(username, password);
        }
    }
    
    private static boolean authenticateUserSQLite(String username, String password) {
        try {
            PreparedStatement stmt = getConnection().prepareStatement(
                "SELECT COUNT(*) FROM users WHERE username = ? AND password = ?"
            );
            stmt.setString(1, username);
            stmt.setString(2, password); // In a real app, use password hashing
            
            ResultSet rs = stmt.executeQuery();
            rs.next();
            return rs.getInt(1) > 0;
        } catch (SQLException e) {
            System.err.println("Error authenticating user: " + e.getMessage());
            return false;
        }
    }
    
    private static boolean authenticateUserInMemory(String username, String password) {
        UserData user = inMemoryUsers.get(username);
        if (user != null && user.password.equals(password)) {
            System.out.println("User authenticated: " + username);
            return true;
        }
        System.out.println("Authentication failed for: " + username);
        return false;
    }
    
    // Close the database connection
    public static void closeConnection() {
        try {
            if (useSQLite && connection != null && !connection.isClosed()) {
                connection.close();
                System.out.println("SQLite database connection closed.");
            }
        } catch (SQLException e) {
            System.err.println("Error closing database connection: " + e.getMessage());
        }
    }
}
