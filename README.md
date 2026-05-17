
# Skyways JavaFX Project

A strategic airport management simulator built with JavaFX and Maven.

## Features
What This App does:
    Flight Dispatching: Manage a queue of diverse aircraft including Commercial Jets, Cargo Freighters, and Private Charters.

    Resource Management: Monitor and restock essential supplies like Fuel, Meals, and Baggage.

    Economic Simulation: Earn charges from successful flight clearances to grow your airport budget.

    Persistence: Save and load your game state to continue your progress.

## 📌 Description

This is a cross-platform JavaFX application built using Maven.
The project does not require manual installation of JavaFX or Maven.

---

## ⚙️ Requirements

* Java 17 or higher installed

Check Java version:

```
java -version
```

---

## 🚀 How to Run

### ▶️ Windows (PowerShell)
cd #the name of the main folder all files located#
```
.\mvnw.cmd clean javafx:run
```

---

### ▶️ macOS / Linux

```
chmod +x mvnw
./mvnw clean javafx:run
```

---

## 📁 Project Structure

```
skyways/
 ├── controller/  # Application logic and UI event handling
 ├── manager/     # Core systems: Depot, Flight Queue, and Save/Load
 ├── model/       # OOP Hierarchy: Aircraft, Cargo, Commercial, Private
 ├── service/     # Utility logic: Ground services and Flight generation
 └── ui/          # JavaFX layouts and Dashboard components
```

---

## 🛠️ Technologies Used

* Java
* JavaFX
* Maven (via Maven Wrapper)

---

## ✅ Notes

* JavaFX is automatically downloaded by Maven.
* No manual configuration is required.
* Works on Windows, macOS, and Linux.

This project uses Maven Wrapper to ensure consistent build across all platforms.


⚠️ Troubleshooting

VS Code Issues
If you see red lines under your JavaFX libraries in MainApp.java:
    Press Ctrl + Shift + P (or Cmd + Shift + P on Mac)
    Type Java: Clean Java Language Server Workspace or Developer: Reload Window
    Press Enter.

JAVA_HOME or Script Errors (Windows)
If you get an error stating "The JAVA_HOME environment variable is not defined correctly":
    Ensure your project path does not contain non-English characters (like ü) or spaces.
    Avoid running the project from directories like OneDrive which may cause path issues.
    Moving the project folder to a simpler path like C:\projects\skyways often resolves these issues.
    (Recomended way move your project folder to the C disk)

Permission Denied (macOS/Linux)
If you get a "Permission denied" error when running ./mvnw, ensure you have run:
    chmod +x mvnw

If you see bad interpreter: No such file or directory, it might be due to Windows line endings. Fix it with:
    tr -d '\r' < mvnw > mvnw.tmp && mv mvnw.tmp mvnw && chmod +x mvnw