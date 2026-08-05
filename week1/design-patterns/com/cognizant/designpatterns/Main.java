package com.cognizant.designpatterns;

public class Main {
    public static void main(String[] args) {
        System.out.println("Testing Singleton Pattern...");

        // Attempt to get multiple instances
        DatabaseConnection conn1 = DatabaseConnection.getInstance();
        DatabaseConnection conn2 = DatabaseConnection.getInstance();

        // Verify that both references point to the same object
        if (conn1 == conn2) {
            System.out.println("Success: Both variables contain the same instance.");
        } else {
            System.out.println("Error: Different instances were created.");
        }

        conn1.connect();
    }
}
