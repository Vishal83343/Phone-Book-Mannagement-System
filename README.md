# 📖 Phone Book Management System

A robust and user-friendly Phone Book Management System built using **Java**. This desktop application allows users to securely log in and efficiently manage their contacts, including adding, viewing, searching, updating, and deleting contact details.

## 🚀 Features

Based on the project structure, the application provides the following functionalities:

- **🔐 User Authentication:** Secure login system to restrict unauthorized access (`login.java`).
- **🏠 Interactive Dashboard:** A main home screen to navigate through different features (`home.java`).
- **➕ Add Contacts:** Easily enter and save new contact details (`EntryData.java`).
- **👀 View All Contacts:** Display a complete list of all saved contacts in a structured format (`ViewAllData.java`).
- **🔍 Search Contacts:** Search for specific contacts efficiently using different criteria (`SearchData.java`, `SearchDataTable.java`).
- **✏️ Edit/Update Contacts:** Search and modify existing contact details (`EditData.java`, `SearchNameForEdit.java`, `SearchDataTableForEdit.java`).
- **🗑️ Delete Contacts:** Remove unwanted or outdated contacts from the database (`DeleteContact.java`).
- **🗄️ Database Integration:** Seamless database connectivity for persistent data storage (`ConnectionClass.java`).

## 🛠️ Technologies Used

- **Language:** Java (Core Java / Swing / AWT)
- **Database Connectivity:** JDBC (Java Database Connectivity)
- **Database:** MySQL / Oracle (Configure in `ConnectionClass.java`)

## 📁 File Structure Overview

| File Name | Description |
| :--- | :--- |
| `login.java` | Handles the user authentication process. |
| `home.java` | The main dashboard/menu of the application. |
| `ConnectionClass.java` | Manages the database connection (JDBC drivers, URLs, credentials). |
| `EntryData.java` | Form module to add new contact entries to the database. |
| `ViewAllData.java` | Retrieves and displays all records from the database. |
| `SearchData.java` / `SearchDataTable.java` | Handles searching functionality and displaying results in a table. |
| `EditData.java` / `SearchNameForEdit.java` | Modules responsible for locating and updating existing records. |
| `DeleteContact.java` | Module to delete a contact from the database. |

## 💻 Prerequisites

Before running this project, ensure you have the following installed on your system:
1. **Java Development Kit (JDK):** Version 8 or higher.
2. **Database System:** MySQL Workbench, XAMPP, or any preferred SQL database.
3. **JDBC Driver:** MySQL Connector/J (or relevant driver for your database) added to your project's build path/classpath.
4. **IDE (Optional but recommended):** Eclipse, IntelliJ IDEA, or VS Code.

## ⚙️ How to Run the Project

1. **Clone the repository:**
   ```bash
   git clone https://github.com/Vishal83343/Phone-Book-Mannagement-System.git
