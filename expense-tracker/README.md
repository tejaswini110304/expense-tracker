# Smart Expense Tracker API
## Features
- Add Expense
- View All Expenses
- Filter by Category
- Calculate Total Expenses
- Calculate Total Expenses by Category
- Delete Expense
## Technologies Used
- Java
- Spring Boot- Maven

## Run Project
Clone the project
```bash
git clone <repository-url>
```

Go to project

```bash
cd expense-tracker
```

Install dependencies

```bash
mvn clean install
```

Run application

```bash
mvn spring-boot:run
```

Server runs on

```
http://localhost:9090
```

## API Endpoints

POST /expenses

GET /expenses

GET /expenses/category/{category}

GET /expenses/total

GET /expenses/total/{category}

DELETE /expenses/{id}

## Run Tests

```bash
mvn test
```