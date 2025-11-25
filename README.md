# 🏥 Hospital REST API with Spring Boot

This project is a backend **Hospital Management System** built using **Java** and **Spring Boot**. It provides RESTful API endpoints to manage hospital operations such as doctors, patients, and appointments. It follows the N-Layer Architecture principles and uses standard industry practices.

## 🚀 Features

* **Doctor Management:** Create, retrieve, update, and delete doctor records.
* **Patient Management:** Manage patient information and history.
* **Appointment System:** Schedule and manage appointments between doctors and patients.
* **RESTful Architecture:** Follows standard HTTP methods (GET, POST, PUT, DELETE) and status codes.
* **Database Integration:** Persistent data storage using ORM (Hibernate/JPA).

## 🛠️ Tech Stack

* **Language:** Java 24
* **Framework:** Spring Boot 
* **Data Access:** Spring Data JPA, Hibernate
* **Database:** PostgreSQL 
* **Build Tool:** Maven
* **Tools:** Lombok, Postman (for testing)

---

## ⚙️ Getting Started

Follow these instructions to get a copy of the project up and running on your local machine.

### Prerequisites

* JDK 17 or higher
* Maven
* A Database (PostgreSQL or MySQL) installed and running
* Git

### Installation

1.  **Clone the repository:**
    ```bash
    git clone [https://github.com/emrehansmsk194/HospitalRestAPISpringBoot.git](https://github.com/emrehansmsk194/HospitalRestAPISpringBoot.git)
    cd HospitalRestAPISpringBoot
    ```

2.  **Configure the Database:**
    Open `src/main/resources/application.properties` and update your database credentials:
    ```properties
    spring.datasource.url=jdbc:postgresql://localhost:5432/hospital_db
    spring.datasource.username=your_username
    spring.datasource.password=your_password
    spring.jpa.hibernate.ddl-auto=update
    ```

3.  **Build and Run:**
    ```bash
    mvn spring-boot:run
    ```

The application will start at `http://localhost:8080`.

---

## 🔌 API Endpoints

Here are the main endpoints available in the application.

### 👨‍⚕️ Doctors
| Method | Endpoint | Description |
| :--- | :--- | :--- |
| `GET` | `rest/api/doctor/list` | List all doctors |
| `GET` | `rest/api/doctor/{id}` | Get doctor details by ID |
| `POST` | `rest/api/doctor/save` | Register a new doctor |
| `PUT` | `rest/api/doctor/update/{id}` | Update doctor info |
| `DELETE` | `rest/api/doctor/delete/{id}` | Remove a doctor |

### 🤒 Patients
| Method | Endpoint | Description |
| :--- | :--- | :--- |
| `GET` | `rest/api/patient/list` | List all patients |
| `GET` | `rest/api/patient/{id}` | Get patient details by ID |
| `POST` | `rest/api/patient/save` | Register a new patient |
| `PUT` | `rest/api/patient/update/{id}` | Update patient info |
| `DELETE` | `rest/api/patient/delete/{id}` | Remove a patient |

### 📅 Appointments
| Method | Endpoint | Description |
| :--- | :--- | :--- |
| `GET` | `rest/api/appointment/list` | List all appointments |
| `GET` | `rest/api/appointment/{id}` | Get appointment details by ID |
| `POST` | `rest/api/appointment/save` | Register a new appointment |
| `PUT` | `rest/api/appointment/update/{id}` | Update appointment info |
| `DELETE` | `rest/api/appointment/delete/{id}` | Remove an appointment |

### Recipes
| Method | Endpoint | Description |
| :--- | :--- | :--- |
| `GET` | `rest/api/recipe/list` | List all recipes |
| `GET` | `rest/api/recipe/{id}` | Get recipe details by ID |
| `POST` | `rest/api/recipe/save` | Register a new recipe |
| `PUT` | `rest/api/recipe/update/{id}` | Update recipe info |
| `DELETE` | `rest/api/recipe/delete/{id}` | Remove a recipe |
---

## 🧪 JSON Examples

**Create Doctor (POST):**
```json
{
  "name": "Emrehan Şimşek",
  "branch": "Cardiology"
}
