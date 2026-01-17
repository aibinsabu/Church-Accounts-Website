# Church Account Software

A robust Java Spring Boot application for managing church finances, members, and reports.

## Features
- **Dashboard**: Real-time view of Total Income, Expenses, and Net Balance.
- **Member Management**: Add and track church members.
- **Transactions**: Record Tithes, Offerings, and Expenses.
- **Financial Reporting**: Automatic calculation of balances.
- **Premium UI**: Modern Glassmorphism design aesthetics.

## How to Run

### Option 1: Using an IDE (Recommended)
1.  Open this folder (`d:\Church Account Software`) in **IntelliJ IDEA**, **Eclipse**, or **VS Code**.
2.  Wait for the project to index and download Maven dependencies.
3.  Locate `src/main/java/com/church/accounting/ChurchAccountingApplication.java`.
4.  Right-click and select **"Run ChurchAccountingApplication"**.
5.  Open your browser to: [http://localhost:8080](http://localhost:8080).

### Option 2: Command Line (If Maven is installed)
1.  Open a terminal in this directory.
2.  Run: `mvn spring-boot:run`.
3.  Access the app at `http://localhost:8080`.

## Database
- The application uses **H2 Database** in file mode.
- Data is stored in: `./data/churchdb`.
- To view the database directly, go to: [http://localhost:8080/h2-console](http://localhost:8080/h2-console).
    - JDBC URL: `jdbc:h2:file:./data/churchdb`
    - User: `sa`
    - Password: `password`

## Initial Setup
- The system automatically creates default categories (Tithe, Offering, Utilities, etc.) when you first run it.
