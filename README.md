<div align="center">

# 🦄 DataGen: The GraphQL Unicorn ✨
### Generate, Query, and Scale your mock data with style.

[![Spring Boot](https://img.shields.io/badge/Spring_Boot_3.2-6DB33F?style=for-the-badge&logo=spring-boot&logoColor=white)](#)
[![Java 21](https://img.shields.io/badge/Java_21-007396?style=for-the-badge&logo=java&logoColor=white)](#)
[![GraphQL](https://img.shields.io/badge/GraphQL-E10098?style=for-the-badge&logo=graphql&logoColor=white)](#)
[![MySQL](https://img.shields.io/badge/MySQL-4479A1?style=for-the-badge&logo=mysql&logoColor=white)](#)

<img src="https://images.unsplash.com/photo-1618005182384-a83a8bd57fbe?q=80&w=2564&auto=format&fit=crop" width="100%" style="border-radius: 12px; margin: 20px 0;" alt="Colorful abstract aesthetic background">

*Unleash the power of batch data generation met with lightning-fast GraphQL querying. It's not just a backend; it's a whole vibe.* 💅

</div>

---

## 🔮 What's the tea? 

Tired of boring, slow data seeding? **DataGen** is your next-gen Spring Boot engine built to bulk-generate high-volume data in the blink of an eye, and serve it up gracefully through a pristine **GraphQL** API. Perfect for scaling tests, frontend mocking, or just flexing your backend architecture. 🚀

### ✨ Main Features

* **⚡ Batch Mode Activated**: Generate thousands of records simultaneously via our blazing-fast REST endpoint.
* **🕸️ GraphiQL Magic**: A fully paginated, sortable, and filterable GraphQL layer that lets you fetch *exactly* what you need, nothing you don't.
* **📊 Interactive Dashboard**: A gorgeous, dynamic UI with real-time multi-filtering (Date, Amount, ID, Status) built right into the app.
* **💅 Modern Tech Stack**: Java 21 + Spring Boot 3.2. We are living in the future.
* **📖 Self-Documenting**: Swagger UI for your REST hits and GraphiQL for your query explorations. No cap.

---

## 🛠️ The Setup (No stress, just vibes)

Before we start, make sure you have the basics:
- **Java 21** ☕
- **MySQL Server** 🐬 (running on port `3306`)

### 1. Prep your Database
Make sure you have a `datagen_db` schema ready, or let Spring Data JPA conjure it for you. 
> **Note**: Update your `src/main/resources/application.yml` if your local MySQL uses a specific username/password (it currently defaults to `root` and `""`).

### 2. Run the Engine
Open your terminal and drop this command:

```bash
./gradlew bootRun
```
*(Watch the Spring Boot magic happen on `localhost:8080`)* 🌈

---

## 🎮 Playground / Endpoints

<div align="center">
  <img src="https://media.giphy.com/media/v1.Y2lkPTc5MGI3NjExMGI5NGE5N2RiYzY5ZTUwMjUyYzhmYjU4YmVkYTE4Zjc4MjIzNzU4ZCZlcD12MV9pbnRlcm5hbF9naWZzX2dpZklkJmN0PWc/L1R1tvI9svkIWwpVYr/giphy.gif" width="400" style="border-radius: 12px;" alt="Coding aesthetic GIF">
</div>

<br>

### 💥 1. View the Dashboard
Head over to **[http://localhost:8080/](http://localhost:8080/)** to access the dynamic web dashboard. You can search by precise decimal amounts, select dates from the calendar, and sort any column!

### 💥 2. Generate the Data (REST)
Hit the endpoint to seed your database in bulk via POST:

```http
POST http://localhost:8080/api/v1/generate?count=5000
```
*Pro-tip: Test this directly in [Swagger UI](http://localhost:8080/swagger-ui.html).*

### 🦋 3. Query the Cosmos (GraphQL API)
Your GraphQL endpoint runs at `POST http://localhost:8080/graphql`.
You can interact with it via the **[GraphiQL Interface](http://localhost:8080/graphiql)**. Try out this spell to test the advanced multi-filtering:

```graphql
query {
  getGeneratedData(page: 0, size: 5, status: "PENDING", amount: 3654.50) {
    pageNumber
    totalPages
    totalElements
    content {
      id
      referenceCode
      status
      amount
      createdAt
    }
  }
}
```

---

<div align="center">
  <p>Built with 💖 and immaculate vibes.</p>
</div>
