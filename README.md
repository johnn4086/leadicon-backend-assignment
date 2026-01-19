# Leadicon Backend Assignment

### Spring Boot Rule Engine API

This project is a backend rule engine built using **Spring Boot**.
It allows dynamic rule creation and evaluates transactions based on those rules.

---

##  Features

* REST APIs for rule management
* Dynamic rule evaluation
* In-memory rule storage
* JavaScript rule execution using Nashorn engine
* Clean project structure
* Easy to test using Postman

---

## Tech Stack

* Java 17
* Spring Boot 3.4.0
* Maven
* Nashorn JavaScript Engine

---

## Project Structure

```
src/main/java/com/leadicon/ruleengine
│
├── RuleEngineApplication.java
├── controller
│   └── RuleController.java
├── model
│   ├── Rule.java
│   └── Transaction.java
├── service
│   └── RuleService.java
└── storage
    └── RuleStorage.java
```

---

## How to Run

### 1. Clone repository

```
git clone <your-github-repo-link>
cd backend-intern
```

### 2. Run application

```
mvn spring-boot:run
```

Server runs on:

```
http://localhost:8080
```

---

## API Endpoints

### 1 Add Rules

**POST**

```
/api/rules
```

**Request Body**

```json
[
  {"condition": "amount > 1000 && type == 'credit'"},
  {"condition": "category == 'grocery'"}
]
```

---

### 2️ Evaluate Transactions

**POST**

```
/api/evaluate
```

**Request Body**

```json
[
 {"id":1,"amount":2500,"type":"credit","category":"electronics"},
 {"id":2,"amount":120,"type":"debit","category":"grocery"},
 {"id":3,"amount":800,"type":"credit","category":"fashion"}
]
```

**Response**

```json
[
 {
  "id": 1,
  "amount": 2500.0,
  "type": "credit",
  "category": "electronics"
 },
 {
  "id": 2,
  "amount": 120.0,
  "type": "debit",
  "category": "grocery"
 }
]
```

---

### 3️ Get All Rules

**GET**

```
/api/rules
```

---

##  Testing

Use **Postman** or **Thunder Client** to test APIs.

---

## Submission

* Upload on GitHub
* Share repository link

---

## Author

**John Antony**
Backend Intern Applicant

---

## Notes

* Rules are stored in memory (no database used)
* Application uses Nashorn JS engine for dynamic rule evaluation

---

Thank you! 
