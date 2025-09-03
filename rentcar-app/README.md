# RentCar App (Minimal JavaFX + MySQL + Docker)

This project contains:
- A minimal JavaFX application (Maven) that connects to MySQL and can insert a sample record.
- `Dockerfile` to build the application image.
- `docker-compose.yml` to run MySQL (5.7) and the app service.
- `docker/mysql/init.sql` to initialize the database and table.

## Requirements

- Docker & Docker Compose installed.
- Java 17+ for local builds (if building without Docker).
- To run the JavaFX GUI inside Docker you need an X11 server (Linux) or additional setup on macOS/Windows.
  The easiest path is to run the app locally with `mvn package` and `mvn javafx:run` or run jar.

## How to run with Docker Compose (headless mode / GUI caveat)

1. Build and start services:
   ```
   docker-compose up --build
   ```
   This starts MySQL and the `app` service. Note: the app image runs the Java application, but showing a JavaFX window from a container requires X11/Wayland forwarding (not configured here).

2. If you only want the database for use by another app:
   - Use `jdbc:mysql://localhost:3306/rentcardb` from host apps (change connection host accordingly).

## Files of interest

- `Dockerfile` - multi-stage build that packages the app jar.
- `docker-compose.yml` - defines `mysql` and `app` services.
- `docker/mysql/init.sql` - creates `rentcardb` and `customers` table.

