# 🚀 AutomationExercise API Testing

<p align="center">

![Java](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![REST Assured](https://img.shields.io/badge/REST%20Assured-009688?style=for-the-badge)
![Postman](https://img.shields.io/badge/Postman-FF6C37?style=for-the-badge&logo=postman&logoColor=white)
![TestNG](https://img.shields.io/badge/TestNG-DD0031?style=for-the-badge)
![JSON](https://img.shields.io/badge/Test%20Data-JSON-blue?style=for-the-badge)
![Allure](https://img.shields.io/badge/Allure-Reports-purple?style=for-the-badge)

</p>

---

# 📖 About the Project

This repository demonstrates a complete **API Testing Framework** developed for the **Automation Exercise** REST API.

The project combines **manual API testing using Postman** with **automated API testing using REST Assured**, following a reusable and maintainable framework design.

A total of **14 API endpoints** were tested with request and response validation, data-driven testing, authentication handling, and detailed reporting.

---

# 🎯 Objectives

- Validate REST API functionality.
- Perform manual API testing using Postman.
- Automate API testing using REST Assured.
- Validate responses using automated assertions.
- Generate professional execution reports using Allure.
- Apply data-driven testing using JSON.

---

# 🌐 API Under Test

**Automation Exercise API**

https://automationexercise.com/api

The API provides endpoints for product management, user accounts, authentication, brands, search functionality, and other e-commerce operations.

---

# 🛠 Tech Stack

- Java
- REST Assured
- Postman
- TestNG
- Maven
- JSON
- DTO (POJO)
- Allure Reports

---

# 🏗 Framework Architecture

```text
Tests
   │
   ▼
API Classes
   │
   ▼
DTOs (POJOs)
   │
   ▼
Utilities
(JSONReader, ConfigReader, PropertiesReader)
   │
   ▼
REST Assured
   │
   ▼
Automation Exercise API
```

---

# ✨ Framework Features

✔ Manual API Testing using Postman

✔ Automated API Testing using REST Assured

✔ Data-Driven Testing using JSON

✔ DTO (POJO) Request & Response Mapping

✔ Configuration using Properties File

✔ Reusable Utility Classes

✔ Authentication Support

✔ Request & Response Validation

✔ Allure Report Integration

---

# 📂 Project Structure

```text
src
│
├── main
│   ├── java
│      ├── DTOs
│      ├── Utils
│
│   ├── resources
│      ├── TestData
│
├── test
│   ├── java
│      ├── Tests
│
└── testng.xml
```

---

# 📊 API Test Coverage

| Category | Status |
|----------|:------:|
| Products API | ✅ |
| Brands API | ✅ |
| Search Product API | ✅ |
| User Account API | ✅ |
| Authentication APIs | ✅ |
| POST Requests | ✅ |
| GET Requests | ✅ |

**Total Automated Endpoints:** **14**

---

# 🔍 API Validations

The automated tests validate:

- ✅ HTTP Status Codes
- ✅ Response Body
- ✅ Response Headers
- ✅ Response Time
- ✅ Response Messages
- ✅ Authentication
- ✅ Error Handling
- ✅ Expected Data

---

# 🔄 Testing Workflow

```text
Postman Exploration
        │
        ▼
Identify Endpoints
        │
        ▼
Create JSON Test Data
        │
        ▼
Implement DTO Models
        │
        ▼
Automate using REST Assured
        │
        ▼
Validate Responses
        │
        ▼
Generate Allure Reports
```


---

# 📈 Reporting

The framework integrates **Allure Reports** to provide detailed execution reports including:

- Test Status
- Passed & Failed Tests
- Request Validation
- Response Validation
- Execution Summary


---

# 🔐 Authentication

The framework supports both:

- Public API Endpoints
- Authenticated API Endpoints

Authentication is handled according to the endpoint requirements.


---

# 🎥 Project Demonstration


📹 **Watch the project walkthrough:** (https://youtu.be/Vn4Li-5yLoo)

---


# 💡 Skills Demonstrated

- REST API Testing
- Manual API Testing
- API Automation
- REST Assured
- Postman
- DTO (POJO) Design
- Data-Driven Testing
- JSON Parsing
- Request Validation
- Response Validation
- Test Automation Framework Design
- Allure Reporting

---

# 📚 Key Learning Outcomes

Through this project, I gained hands-on experience in designing and implementing an API automation framework using REST Assured.

The project strengthened my understanding of REST principles, request and response validation, authentication, DTO modeling, reusable framework design, and automated reporting.

---

# 👨‍💻 Author

**Mostafa Mahmoud**

Software Test Engineer
