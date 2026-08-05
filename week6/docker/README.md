# Module 13 - Containerization Using Docker

This folder contains the Docker configuration to containerize the Spring Boot REST API application created in Modules 5-7.

## Exercise: Dockerfile Creation
The `Dockerfile` defines the environment and instructions to run the Spring Boot application inside a Docker container using an OpenJDK base image.

### How to use:
Assuming you have Docker installed and have built the Spring Boot application (`mvn clean package`), you can build and run the Docker image from this directory:

1. Build the Docker image:
   ```bash
   docker build -t cognizant-api:latest .
   ```
2. Run the Docker container:
   ```bash
   docker run -p 8080:8080 cognizant-api:latest
   ```
