# GenAI-Inventory

> A Smart Inventory Management System built with Java JSP/Servlets and a Python Flask AI microservice, backed by MySQL.

![Java](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Jakarta EE](https://img.shields.io/badge/Jakarta%20EE-007396?style=for-the-badge&logo=java&logoColor=white)
![MySQL](https://img.shields.io/badge/MySQL-4479A1?style=for-the-badge&logo=mysql&logoColor=white)
![Python](https://img.shields.io/badge/Python-3776AB?style=for-the-badge&logo=python&logoColor=white)
![Flask](https://img.shields.io/badge/Flask-000000?style=for-the-badge&logo=flask&logoColor=white)
![Apache Tomcat](https://img.shields.io/badge/Tomcat-10+-F8DC75?style=for-the-badge&logo=apache-tomcat&logoColor=black)

---

## Project Overview

**GenAI-Inventory** is a full-stack inventory management system built for an academic software engineering project.

It combines:
- A **Jakarta Servlet/JSP web application (IMS_D43)** deployed on Apache Tomcat
- A **Python Flask AI microservice** for analytics and predictions
- A **MySQL database** for persistent storage

### Architecture
- Java Web App → Handles authentication, inventory, sales, reports
- Flask API → AI insights, restock prediction, trend analysis
- MySQL → Central data storage

---

## Features

### Authentication
- Secure login system
- Session-based access control

### Inventory Management
- Add / update / delete products
- Stock level tracking
- Low-stock detection

### Sales Management
- Record sales transactions
- Invoice generation
- Sales history tracking

### Dashboard & Reports
- Summary dashboard
- Sales & inventory analytics
- Chart.js visualisation
- Exportable reports

### AI Insights (Flask API)
- Stock replenishment suggestions
- Sales trend forecasting
- Inventory movement predictions

---

## Technologies Used

| Layer | Technology |
|------|------------|
| Backend | Java (JDK 17+) |
| Web Framework | Jakarta Servlet + JSP |
| Server | Apache Tomcat 10.1+ |
| Database | MySQL 8+ |
| ORM Layer | JDBC |
| AI Service | Python 3 + Flask |
| Frontend | JSP, HTML, CSS, Bootstrap |
| Charts | Chart.js |

---

## Project Structure

```
GenAI-Inventory/
├── ai_api/ # Flask AI microservice
│ ├── app.py
│ └── requirements.txt
│
├── IMS_D43/ # Java Web Application
│ ├── src/
│ │ └── java/
│ │ ├── dao/
│ │ ├── model/
│ │ └── servlet/
│ │
│ ├── web/
│ │ ├── WEB-INF/
│ │ │ ├── web.xml
│ │ │ └── lib/
│ │ ├── *.jsp
│ │ ├── css/
│ │ └── js/
│ │
│ ├── build.xml
│ └── nbproject/
│
├── inventory_db.sql
├── generate_sales.py
└── README.md
```

---

## Prerequisites

|_Tool         _|_      Version    _|
| Java JDK      |        17+        |
| Apache Tomcat |        10.1+      |
| MySQL         |        8+         |
| Python        |        3.10+      |
|_Git          _|_       Latest    _|

---

## Database Setup

### 1. Create database
```sql
CREATE DATABASE inventory_db;
```

### 2. Import the schema and seed data

**Windows:**
```cmd
mysql -u root -p inventory_db < inventory_db.sql
```

**Linux / macOS:**
```bash
mysql -u root -p inventory_db < inventory_db.sql
```

### 3. Configure the database connection in the Java application

Open `IMS_D43/src/java/dao/DBConnection.java` (or equivalent connection utility) and update the credentials:

```java
private static final String URL      = "jdbc:mysql://localhost:3306/inventory_db";
private static final String USER     = "root";
private static final String PASSWORD = "your_password";
```

### 4. Verify the tables

```sql
USE inventory_db;
SHOW TABLES;
```

---

## Python AI API Setup

The `ai_api` folder is located at the **project root**, not inside `IMS_D43`.

It is recommended to use a **virtual environment** to isolate the project's Python dependencies from your system installation. This prevents version conflicts between projects.

### Windows

```cmd
cd ai_api
python -m venv venv
venv\Scripts\activate
pip install -r requirements.txt
python app.py
```

### Linux

```bash
cd ai_api
python3 -m venv venv
source venv/bin/activate
pip install -r requirements.txt
python3 app.py
```

### macOS

```bash
cd ai_api
python3 -m venv venv
source venv/bin/activate
pip install -r requirements.txt
python3 app.py
```

The API will start on `http://localhost:5000` by default.

**To deactivate the virtual environment when finished:**
```bash
deactivate
```

---

## Java Application Setup

### 1. Open the project in NetBeans
- Launch NetBeans IDE.
- Go to **File → Open Project** and select the `IMS_D43` folder.

### 2. Configure Apache Tomcat
- Go to **Tools → Servers → Add Server**.
- Select **Apache Tomcat** and point it to your Tomcat installation directory.

### 3. Configure database credentials
- Update `DBConnection.java` with your MySQL username and password (see [Database Setup](#-database-setup)).

### 4. Build and Run
- Right-click the project in the Projects panel and select **Clean and Build**.
- Click **Run Project** (or press `F6`).
- Tomcat will start and the application will open in your browser at `http://localhost:8080/IMS_D43/`.

> **Note:** Make sure the Python Flask API is running before accessing any AI Insights features in the application.

---

## Default Login Credentials

| Username | Password  |
|----------|-----------|
| `admin`  | `admin123`|
| `staff1`  | `staff123`|

> **Warning:** Change default credentials before deploying to any non-local environment.

---

## Screenshots

### Login Page
![Login Page](screenshots/login.png)

### Dashboard
![Dashboard](screenshots/dashboard.png)

### Inventory Management
![Inventory](screenshots/inventory.png)

### Sales Page
![Sales](screenshots/sales.png)

### AI Insights
![AI Insights](screenshots/ai_insights.png)

---

## Security Notes

This is an academic project. Before using in any production or publicly accessible environment:

- Hash passwords using a secure algorithm (e.g., bcrypt) — plain-text password storage is not acceptable in production.
- Use environment variables or a secrets manager for database credentials; never hard-code them.
- Use prepared statements (parameterised queries) throughout the DAO layer to prevent SQL injection.
- Configure HTTPS on Tomcat using a valid SSL certificate.
- Never commit credentials, API keys, or `.env` files to version control.

---

## GitHub — What Not to Commit

Make sure your `.gitignore` excludes the following:

```gitignore
# Java build artifacts
build/
dist/
*.class
*.war

# NetBeans private config
nbproject/private/

# Python virtual environment
venv/
__pycache__/
*.pyc

# Environment files
.env
```

These files are either machine-generated, environment-specific, or potentially contain sensitive data.

---

## Author

**Dulmina**
* **GitHub:** [@ggdulmina](https://github.com/ggdulmina)
* **Institution:** Sri Lanka Institute of Advanced Technological Education (SLIATE)
* **Qualification:** Higher National Diploma in Information Technology (NVQ Level 6)

---

> Built as part of the Enterprise Architecture module — academic year 2024/2025.

