# Digital Wallet / Mini-Fintech API

## Functional Description
The Digital Wallet project is an enterprise-grade backend application designed to handle financial transactions securely and efficiently. Built with Java 17 and Spring Boot 3, it acts as the core ledger for a mini-fintech ecosystem. It manages user wallets, maintains accurate balances, and records an immutable history of all transactions (credits, debits, and transfers). The system enforces strict business rules, such as preventing overdrafts (Insufficient Funds), and uses atomic transactions to prevent double-spending and ensure data consistency.

## Prerequisites
- **Java Development Kit (JDK):** Version 17 or higher.
- **Build Tool:** Apache Maven 3.8.x (or utilize the provided Maven wrapper `mvnw`).
- **IDE:** IntelliJ IDEA, Eclipse, or Visual Studio Code.
- **Testing Tools:** Postman, Insomnia, or basic `curl` commands.

## Execution of the Project
Since this project relies on an in-memory H2 database, no external database setup or Docker containers are required. 

To compile and run the application locally using Maven:
1. Navigate to the root directory of the project.
2. Execute the following command:
   ./mvnw spring-boot:run
   (On Windows, use `mvnw.cmd spring-boot:run`)
3. The application will start on port `8080`.
4. The H2 Database console can be accessed at `http://localhost:8080/h2-console` (JDBC URL: `jdbc:h2:mem:walletdb`, User: `sa`, Password: `password`).

## Table of Endpoints

| HTTP Method | Endpoint | Description | Request Body | Response Status |
|---|---|---|---|---|
| **POST** | `/api/v1/wallets` | Creates a new wallet for a user with 0.00 balance. | `{"userId": "string"}` | `201 Created` |
| **GET** | `/api/v1/wallets/{id}` | Retrieves the current balance and details of a wallet. | *None* | `200 OK` |
| **POST** | `/api/v1/transactions/transfer` | Executes a transfer between two wallets. | `{"sourceWalletId": 1, "targetWalletId": 2, "amount": 50.00}` | `200 OK` |

## Usage and Common Scripts

**1. Create a Wallet for User A (Source):**
```bash
curl -X POST http://localhost:8080/api/v1/wallets \
-H "Content-Type: application/json" \
-d '{"userId": "user-A-123"}'