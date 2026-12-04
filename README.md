# Expense Tracker (Java Full-Stack)

Spring Boot + Spring Security (JWT) + MySQL backend, React (Vite) frontend.

## Features
- Register / Login (BCrypt password hashing, JWT token, duplicate email blocked)
- Each user sees only their own expenses
- Add, view, edit, delete expenses (title, amount, category, date, description)
- Categories: Food, Travel, Shopping, Bills, Health, Other
- Dashboard: total, current month, recent transactions, spending by category
- Filters: by category and by month

## Requirements
Java 17, Maven 3.9+ (or IntelliJ/Eclipse/VS Code with Maven), MySQL 8, Node.js 18+

## 1. Run the backend
1. Start MySQL.
2. Open `backend/src/main/resources/application.properties` and set `spring.datasource.password` to your MySQL password.
   The database `expense_tracker` and its tables are created automatically.
3. In the `backend` folder run:
   ```
   mvn spring-boot:run
   ```
   (or run `ExpenseTrackerApplication.java` from your IDE). Backend: http://localhost:8080

## 2. Run the frontend
```
cd frontend
npm install
npm run dev
```
Open http://localhost:5173

## 3. Test the APIs in Postman (do this before using React)
| Step | Method | URL | Body (JSON) |
|---|---|---|---|
| Register | POST | /api/auth/register | `{"name":"Rama","email":"rama@test.com","password":"123456"}` |
| Login | POST | /api/auth/login | `{"email":"rama@test.com","password":"123456"}` |
| Add expense | POST | /api/expenses | `{"title":"Lunch","amount":150.50,"category":"FOOD","expenseDate":"2026-12-04","description":"Biryani"}` |
| List all | GET | /api/expenses | - |
| Filter | GET | /api/expenses?category=FOOD&month=2026-12 | - |
| Update | PUT | /api/expenses/1 | same body as add |
| Delete | DELETE | /api/expenses/1 | - |
| Dashboard | GET | /api/dashboard | - |

Base URL is `http://localhost:8080`. After login, copy the `token` and in Postman choose
**Authorization -> Bearer Token** for every expense/dashboard request.
Expected errors: blank/invalid fields -> 400, duplicate email -> 409, wrong password -> 401,
no token -> 401, another user's expense id -> 404.

## Project structure
```
backend/src/main/java/com/expensetracker/
  config/       SecurityConfig (BCrypt, JWT filter, CORS)
  security/     JwtUtil, JwtAuthFilter
  entity/       User, Expense, Category
  repository/   UserRepository, ExpenseRepository
  dto/          request/response classes (records)
  service/      AuthService, ExpenseService, DashboardService
  controller/   AuthController, ExpenseController, DashboardController
  exception/    custom exceptions + GlobalExceptionHandler
frontend/src/   api/axios.js, components/, pages/, App.jsx, index.css
```

## Push to GitHub
```
cd expense-tracker
git init
git add .
git commit -m "Initial commit: Expense Tracker"
git branch -M main
git remote add origin https://github.com/<your-username>/expense-tracker.git
git push -u origin main
```
Create the empty `expense-tracker` repository on GitHub first. Before pushing, replace your MySQL password
in `application.properties` with a placeholder so it is not made public.
