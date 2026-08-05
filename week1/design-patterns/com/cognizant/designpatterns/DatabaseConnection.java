package com.cognizant.designpatterns;

public class DatabaseConnection {
    // Volatile instance to ensure visibility of changes across threads
    private static volatile DatabaseConnection instance;

    // Private constructor to prevent instantiation from outside
    private DatabaseConnection() {
        System.out.println("DatabaseConnection instance created.");
    }

    // Double-checked locking for thread safety and performance
    public static DatabaseConnection getInstance() {
        if (instance == null) {
            synchronized (DatabaseConnection.class) {
                if (instance == null) {
                    instance = new DatabaseConnection();
                }
            }
        }
        return instance;
    }

    public void connect() {
        System.out.println("Connected to the database successfully.");
    }
}
