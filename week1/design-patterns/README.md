# Module 1 - Design Patterns: Singleton

This folder contains an implementation of the Singleton Design Pattern, which is part of the core Engineering Concepts in the Java FSE deep skilling track.

## Exercise: Thread-Safe Singleton
We have created a `DatabaseConnection` class that ensures only a single instance of the connection is created throughout the application's lifecycle. It utilizes double-checked locking to ensure thread safety while maintaining high performance.

### How to run the code:
From within the `week1/design-patterns` directory, execute the following commands in your terminal:

1. Compile the files: 
   ```bash
   javac com/cognizant/designpatterns/*.java
   ```
2. Run the main class:
   ```bash
   java com.cognizant.designpatterns.Main
   ```
