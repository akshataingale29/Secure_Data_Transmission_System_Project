# MongoDB Setup Instructions

## Quick Setup

When you have your MongoDB credentials, follow these steps:

### Option 1: Using DatabaseConfig.java (Recommended)
1. Open `DatabaseConfig.java`
2. Replace the line:
   ```java
   private static final String MONGODB_CONNECTION_STRING = null;
   ```
   With your MongoDB connection string:
   ```java
   private static final String MONGODB_CONNECTION_STRING = "your-mongodb-connection-string";
   ```

### Option 2: Direct Configuration
Add this code before starting the application:
```java
DatabaseConfig.configureMongoDBWithCredentials(
    "your-mongodb-connection-string", 
    "your-database-name"
);
```

## Connection String Examples

### MongoDB Atlas (Cloud)
```
mongodb+srv://username:password@cluster0.xxxxx.mongodb.net/
```

### Local MongoDB
```
mongodb://localhost:27017
```

### MongoDB with Authentication
```
mongodb://username:password@localhost:27017
```

## Required Dependencies

To use MongoDB, you'll need to add the MongoDB Java driver to your classpath:

### Maven
```xml
<dependency>
    <groupId>org.mongodb</groupId>
    <artifactId>mongodb-driver-sync</artifactId>
    <version>4.11.1</version>
</dependency>
```

### Gradle
```gradle
implementation 'org.mongodb:mongodb-driver-sync:4.11.1'
```

### Manual JAR Download
Download from: https://mongodb.github.io/mongo-java-driver/

## Database Structure

The application will create a collection called `users` with documents like:
```json
{
  "_id": "ObjectId",
  "userNo": "1",
  "username": "admin",
  "password": "admin123"
}
```

## Testing

1. After configuring MongoDB, compile and run the application
2. The console will show: "MongoDB database initialized successfully."
3. Default admin user (admin/admin123) will be created automatically

## Fallback Behavior

If MongoDB is not available, the application will automatically fallback to:
1. SQLite database (if SQLite driver is available)
2. In-memory storage (as final fallback)
