# MYDB — Spring Boot Layered Architecture & Web UI

A 5-table layered Spring Boot and Spring Data JPA application built **without Lombok** (using explicit constructors, getters, and setters), paired with a lightweight web interface (`index.html`) for viewing records and creating new entries.

## Tables and Endpoints

* **Customers:** `/api/customers`
* **Employees:** `/api/employees`
* **Products:** `/api/products`
* **Expenses:** `/api/expenses`
* **Transactions:** `/api/transactions`

## Architecture

* **Entity:** Java classes mapped to MySQL database tables.
* **Repository:** Spring Data JPA interfaces handling database queries.
* **Service:** Business rules and validation logic (including `BigDecimal` checks).
* **Controller:** REST endpoints handling HTTP requests (`GET`, `POST`, etc.) and returning JSON responses.
* **Static UI (`src/main/resources/static/index.html`):** Tabbed browser view to list records across all 5 tables and submit new records (`POST`).

## Configuration (`application.properties`)

Configure your local MySQL connection in `src/main/resources/application.properties`:

```properties
spring.application.name=mydb

spring.datasource.url=jdbc:mysql://localhost:3306/mydb
spring.datasource.username=root
spring.datasource.password=YOUR_PASSWORD

spring.jpa.hibernate.ddl-auto=validate
spring.jpa.show-sql=true
spring.jpa.properties.hibernate.format_sql=true
