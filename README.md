## Project Structure

```
ATA_QAExam
├── src
│   └── test
│       └── java
│           └── com
│               └── src
│                   ├── api
│                   │   └── UserAPI.java
│                   ├── base
│                   │   └── BaseTest.java
│                   └── tests
│                       └── UserTest.java
├── pom.xml
└── README.md
```

## Features

- Create User
- Get User
- Update User
- Delete User
- Validate Response
- Parallel-ready structure

## Prerequisites

Install:

- Java 8+ (17.xx is recommended)
- Maven
- Git

## Setup

Clone repository:

```
git clone https://github.com/<your-username>/ATA_QAExam.git
cd ATA_QAExam
```

## Setup Variable

Set API Token in com.src.base at BaseTest.java:

```
TOKEN = "ADD YOUR GOREST API KEY"
```

## Run Tests

```
mvn clean test
```

## Test Coverage

| Test        | Description           |
| ----------- | --------------------- |
| Create User | Create new user       |
| Get User    | Retrieve created user |
| Update User | Update user info      |
| Delete User | Remove user           |
