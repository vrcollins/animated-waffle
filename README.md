# Project Name: Animated Waffle

A RESTful API for that will pull basic information from github

## 🚀 Getting Started

These instructions will help you get a copy of the project up and running on your local machine for development and testing purposes.

### Prerequisites

Before running the application, ensure you have the following installed:

* **Java Development Kit (JDK):** Version 21 or higher (Recommended)
* **Build Tool:** Maven 3.6+

### Installation & Run

1. **Clone the repository:**
```bash
git clone git@github.com:vrcollins/animated-waffle.git
cd animated-waffle

```


2. **Configure the Properties:**
Update the `src/main/resources/application.properties`file.
3. **Build and Run:**
Using Maven:
```bash
./mvn spring-boot:run

```



The application should now be running at `http://localhost:9090`.



## 🏗️ Architecture

This project follows the standard Spring Boot layered architecture to ensure separation of concerns:

* **Controller Layer:** Handles incoming HTTP requests and maps them to service methods.
* **Service Layer:** Contains the business logic of the application.

---

## 🛠️ Tech Stack

* **Framework:** Spring Boot 3.x
* **Language:** Java

---



### Common Endpoints

| Method | Endpoint | Description |
| --- | --- | --- |
| `GET` | `/getuser/{username}` | Retrieve user |

---

## 🧪 Testing

To run the automated tests for this system:

```bash
# Using Maven
./mvn test

```

---

## 📦 Deployment

To create an executable JAR file for production:

```bash
./mvn clean package

```

The JAR file will be located in the `/target` directory. You can run it using:
`java -jar target/github-<version>.jar`

---
