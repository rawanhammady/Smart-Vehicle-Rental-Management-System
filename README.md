# Smart Vehicle Rental Management System

A desktop **Vehicle Rental & Fleet Management System** built with **Java, JavaFX (SceneBuilder), and Maven**. It provides role-based interfaces for **Admins** and **Employees** to manage inventory, customer records, maintenance logs, insurance policies, and rental contracts with persistent file storage.

## Tech Stack
* **Language:** Java
* **UI Framework:** JavaFX & SceneBuilder (`.fxml`)
* **Build & Dependency Management:** Apache Maven (`pom.xml`)

## How to Run
1. Make sure **Java (JDK 17+)** and **Apache Maven** are installed.
2. Open the project folder in **VS Code** (or your preferred IDE) and ensure all files and folders remain in the same root directory.
3. Run the `Main.java` file (or launch via Maven in the terminal):
   ```bash
   mvn clean javafx:run
   ```
4. **Admin Access Code / Password:** `admin123` (placeholder demo password provided solely for testing the admin view)

## System Architecture & UML Diagram

![Vehicle Rental System UML Diagram](<Rawan Ali CS III Project UML.png>)

## Project Structure
```text
├── Main.java / App.java          # Application entry points
├── MainController.java           # Main menu controller
├── AdminController.java          # Admin dashboard logic
├── EmployeeController.java       # Employee operations logic
├── *.fxml                        # SceneBuilder UI layouts
├── vehicles/                     # Vehicle, Car, SUV, EV, Truck models
├── users/                        # Admin, Employee, Customer models & interfaces
├── payments/                     # RentalContract, Payment, InsurancePolicy
├── maintenance/                  # MaintenanceRecord models
├── filehandling/ & loaddata/     # File persistence & startup data loaders
├── VehiclesFiles/ & UsersFiles/  # Persistent text data storage
└── pom.xml                       # Maven configuration
```

# Notes
This project was developed as part of a university programming assignment.

# License
All rights reserved.  
This code is provided for viewing purposes only. Do not copy, reuse, or redistribute without explicit permission from the author.

# Author
Rawan Ali
