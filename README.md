# Java HR Management Systems (3-Tier Layered Architecture)

This repository contains two complete, enterprise-grade HR Management System projects built in Java. Both systems follow a strict **3-Tier Layered Architecture** (Presentation Layer, Business Logic Layer, and Data Access Layer) and utilize advanced Core Java concepts, custom Swing graphical components, and custom report exporting.

---

## 🚀 Projects Overview

```mermaid
graph TD
    subgraph Project 1: Student Monolithic HR App
        PL1[Presentation Layer: StudentUI / DepartmentUI] --> BL1[Business Logic: Managers / DTOs]
        BL1 --> DL1[Data Layer: Serialization / RandomAccessFile]
        DL1 --> FlatFiles[(Flat Files: .data)]
    end

    subgraph Project 2: Employee Network Client-Server HR App
        PL2[Presentation Layer: EmployeeUI / DesignationUI] --> ProxyBL[Proxy BL: Socket Client Proxy]
        ProxyBL -->|TCP Sockets| NetServer[Network Server: Port 5500]
        NetServer --> RealBL[Real Business Logic Layer]
        RealBL --> DBDL[Database DL: JDBC]
        DBDL --> MySQL[(MySQL Database: hrdb)]
    end
```

### 1. Monolithic Student HR System (`studentjavaproject`)
A file-based application designed for standalone offline operations.
* **Storage Engine**: Custom file serialization utilizing `RandomAccessFile` for highly efficient binary data storage.
* **Features**: Full CRUD operations for Departments and Students, search-as-you-type indexing, Aadhar/PAN verification, and custom styled multi-page PDF generation via `iText 7`.

### 2. Client-Server Employee HR System (`javaprojects`)
A distributed client-server application designed for multi-user database-driven network environments.
* **Communication Engine**: Low-level TCP sockets using a multi-threaded request processor to handle client transactions concurrently.
* **Storage Engine**: Relational database storage using MySQL via JDBC.
* **Features**: Centralized `hrserver` managing transactions, proxy design patterns in the client client-side BL, full CRUD operations for Designations and Employees, and iText 7 styled PDF reporting.

---

## 🛠️ Tech Stack & Dependencies
* **Core Language**: Java (JDK 22+)
* **GUI Engine**: Java Swing & AWT (Absolute coordinates layout, custom look-and-feel)
* **Report Generation**: iText 7 PDF library
* **Database (Network Client)**: MySQL 8.0 with JDBC Driver Connector
* **Build System**: Gradle

---

## ⚙️ Setup & Installation

### Prerequisite 1: JDK Installation
Ensure you have **JDK 22** or higher installed. Verify using:
```bash
java -version
javac -version
```

### Prerequisite 2: MySQL Setup (For Client-Server Project only)
1. Install and start a MySQL database instance (e.g., via XAMPP MySQL or MySQL Installer).
2. Run the SQL initialization script located at:
   `DL BL PL MORE/javaprojects/hr/sql/hrdb.sql`
   This automatically creates the database schema (`hrdb`), configurations, database user credentials (`hr`/`hr`), privileges, and tables (`designation` and `employee`).

---

## 📦 Compilation & Packaging

Both projects contain independent Gradle submodules. You can compile all modules at once using the provided PowerShell compilation utility script:

```powershell
# Run the automated build script to compile and package all modules into JARs
powershell -File .\build_and_check.ps1
```

This compiles each layer sequentially, links appropriate classpaths, and packages the outputs into the local libraries directory.

---

## 🏃 Execution Instructions

Run all commands from the `DL BL PL MORE` directory.

### Running Project 1: Student Monolithic App (File-based)
Launch the unified Student HR dashboard:
```bash
java -classpath "studentjavaproject\hr\pl\build\libs\pl.jar;studentjavaproject\hr\bl\build\libs\bl.jar;studentjavaproject\hr\dl\dist\hr-dl-1.0.jar;studentjavaproject\hr\common\dist\hr-common.jar;studentjavaproject\hr\pl\libs\*" com.imagine.machines.hr.pl.Main
```

---

### Running Project 2: Employee Network App (Client-Server)

#### Step 1: Start the central Network Server
Launch the backend server (ensure MySQL is running before executing):
```bash
java -classpath "javaprojects\hr\hrserver\build\libs\hrserver.jar;javaprojects\hr\netcommon\build\libs\netcommon.jar;javaprojects\hr\netserver\build\libs\netserver.jar;javaprojects\hr\bl\build\libs\bl.jar;javaprojects\hr\dbdl\dist\hr-dbdl.jar;javaprojects\hr\common\dist\hr-common.jar;mysqljar\mysql.jar" com.imagine.machines.hr.server.main.Main
```
*The server will start listening for socket connections on **port 5500**.*

#### Step 2: Start the Client GUI Dashboard
In a separate terminal, launch the client-side presentation dashboard:
```bash
java -classpath "javaprojects\hr\pl\build\libs\pl.jar;javaprojects\hr\proxybl\build\libs\proxybl.jar;javaprojects\hr\netclient\build\libs\netclient.jar;javaprojects\hr\netcommon\build\libs\netcommon.jar;javaprojects\hr\common\dist\hr-common.jar;javaprojects\hr\pl\libs\*" com.imagine.machines.hr.pl.Main
```

---

## 📂 Repository Directory Structure
```text
├── DL BL PL MORE/
│   ├── studentjavaproject/      # File-based Monolithic Student App
│   │   ├── hr/
│   │   │   ├── common/          # Shared interfaces and entities
│   │   │   ├── dl/              # Data layer (RAF File serialization)
│   │   │   ├── bl/              # Business logic validation managers
│   │   │   └── pl/              # Swing GUI and TableModels
│   │
│   ├── javaprojects/            # Client-Server DB-driven Employee App
│   │   ├── hr/
│   │   │   ├── common/          # Shared interfaces & POJOs
│   │   │   ├── dbdl/            # Database Data Access layer (JDBC)
│   │   │   ├── bl/              # Server-side business managers
│   │   │   ├── netcommon/       # Network models and protocol rules
│   │   │   ├── netclient/       # Socket client handler
│   │   │   ├── netserver/       # Multi-threaded socket server framework
│   │   │   ├── proxybl/         # Client-side business logic proxy wrappers
│   │   │   ├── hrserver/        # Entry point for the server host
│   │   │   └── pl/              # Client dashboard Swing GUI
│   │
│   ├── mysqljar/                # MySQL Connector-J library dependencies
│   └── SetupDB.java             # Helper class to bootstrap tables
│
└── build_and_check.ps1          # Automation compilation tool script
```
