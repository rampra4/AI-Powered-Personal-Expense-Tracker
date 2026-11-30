# AI-Powered Personal Expense Tracker

An intelligent personal finance management application built using **Java, Spring Boot, Thymeleaf, Spring AI, Google Gemini, and OpenAI ChatGPT APIs**.

This application helps users manage their income and expenses, monitor their available balance, and interact with an AI-powered personal finance assistant using natural language.

Unlike traditional expense trackers that require users to manually navigate through transaction records, this application integrates **AI-powered tool calling** to allow users to add transactions, retrieve financial information, and ask personal finance-related questions through a conversational interface.

---

## 🚀 Key Features

### 1. Income Management
- Add income transactions with relevant details.
- Store and manage income records.
- View all incoming transactions.
- Track different sources of income.

### 2. Expense Management
- Add and manage daily expense transactions.
- View all recorded expenses.
- Track spending patterns and transaction details.
- Validate available balance before recording an expense.
- Prevent expenses that exceed the available balance.

### 3. Balance Management
- Calculate the remaining available balance.
- Maintain an overview of income and expenses.
- Check whether sufficient funds are available before adding an expense.

### 4. AI-Powered Financial Assistant

The application integrates **Spring AI with Google Gemini and OpenAI ChatGPT APIs** to provide an intelligent conversational financial assistant.

Users can interact with the AI using natural language instead of manually navigating through transaction records.

Capabilities include:

- Ask questions about personal finances.
- Get explanations and guidance on finance-related topics.
- Ask questions about income, expenses, and available balance.
- Retrieve transaction information through natural language.
- Interact with the assistant as a personal finance expert.

### 5. Natural Language Transaction Management

Using Spring AI tool calling, the application allows the AI model to interact with backend financial operations.

**Add transactions using natural language:**

Example:

> I spent ₹500 on groceries today.

The AI can identify the transaction details and invoke the appropriate backend tool to record the expense.

**Retrieve transactions using natural language:**

Example queries:

- Show all my expenses from last month.
- How much did I spend on food this week?
- Show my income transactions from November.
- What is my remaining balance?
- How much money did I spend on transportation?

The AI uses registered tools to retrieve relevant transaction information from the database.

---

## 🛠️ Technology Stack

| Technology | Purpose |
|---|---|
| Java | Core programming language |
| Spring Boot | Backend application development |
| Spring AI | AI integration and tool calling |
| Google Gemini API | AI-powered natural language processing |
| OpenAI ChatGPT API | Conversational AI integration |
| Thymeleaf | Server-side frontend rendering |
| MySQL | Relational database |
| Spring Data JPA | Database operations and persistence |
| Maven | Dependency management and build tool |

---

## 🧠 AI Integration Architecture

The application uses Spring AI to connect language models with backend transaction-management functionality.

Instead of allowing the AI model to directly access the database, the application exposes specific backend methods as tools.

### How tool calling works

1. The user submits a natural language query.
2. The query is passed to the AI service.
3. The AI model identifies whether a registered tool is required.
4. Spring AI invokes the corresponding backend method.
5. The backend retrieves or updates the required transaction information.
6. The result is returned to the AI model.
7. The AI generates a natural language response for the user.

### Example architecture

```text
              User
               |
               v
      Natural Language Query
               |
               v
        Spring Boot Backend
               |
               v
          Spring AI
               |
               v
       Gemini / ChatGPT API
               |
               v
        Tool Identification
               |
        +------+------+
        |             |
        v             v
   Add Transaction  Get Transactions
        |             |
        v             v
   Transaction Service
               |
               v
          MySQL Database
               |
               v
        Tool Execution Result
               |
               v
         AI Response
               |
               v
              User
```

---

## 📌 Application Routes

The following routes are based on the controllers currently implemented.

### Transaction Management

| HTTP Method | Endpoint | Description |
|---|---|---|
| GET | `/index` | Displays the application home page |
| GET | `/addIncomeTr` | Displays the income transaction form |
| POST | `/add-income-transaction` | Adds an income transaction |
| GET | `/addExpenseTr` | Displays the expense transaction form |
| POST | `/add-expense-transaction` | Adds an expense transaction |
| GET | `/get-income-transaction` | Displays all income transactions |
| GET | `/get-expense-transaction` | Displays all expense transactions |
| GET | `/check-available-amount` | Displays the remaining balance |

### AI Assistant

| HTTP Method | Endpoint | Description |
|---|---|---|
| GET | `/CallingAi` | Displays the AI assistant interface |
| POST | `/ToolCallingAi` | Accepts a natural language query and returns an AI response |
| GET | `/toolCalling` | Processes a natural language query through the AI service |

**Note:** These are Thymeleaf/MVC routes, not necessarily REST APIs returning JSON. The actual controller mappings and any class-level `@RequestMapping` prefixes determine the final URLs.

---

## 💬 Example AI Interactions

The following examples illustrate the intended conversational experience.

**Adding an expense**

```text
User:
I spent 750 rupees on groceries today.

AI:
Identifies the transaction type, amount,
category and date, then invokes the
expense transaction tool.
```

**Retrieving financial information**

```text
User:
Show me all expenses from the last 7 days.

AI:
Invokes the transaction retrieval tool
and summarizes the matching records.
```

**Checking available balance**

```text
User:
How much money do I have left?

AI:
Retrieves the remaining balance
and explains the result.
```

**Financial guidance**

```text
User:
How can I manage my monthly expenses
and save more money?

AI:
Provides financial guidance based on
the user's question and available context.
```

---

## ⚙️ Getting Started

### Prerequisites

Make sure you have installed:

- Java JDK
- Maven
- MySQL Server
- An IDE such as IntelliJ IDEA
- Google Gemini API key
- OpenAI API key (if using the OpenAI integration)

### 1. Clone the repository

```bash
git clone (https://github.com/rampra4/PersonelExpenseTracker.git)
```

### 2. Navigate to the project directory

```bash
cd <PROJECT_DIRECTORY>
```

### 3. Configure the database

Create a MySQL database:

```sql
CREATE DATABASE expense_tracker;
```

Configure the database connection in `application.properties`:

```properties
spring.datasource.url=jdbc:mysql://localhost:3306/expense_tracker
spring.datasource.username=${DB_USERNAME}
spring.datasource.password=${DB_PASSWORD}
```

### 4. Configure AI API keys

Set your API keys as environment variables.

```text
GOOGLE_GENAI_API_KEY=your_gemini_api_key
OPENAI_API_KEY=your_openai_api_key
```

Configure the corresponding Spring AI model properties in `application.properties` according to the Spring AI dependencies and providers used in your project.

**Important:** Never commit API keys, database passwords, or other sensitive credentials to GitHub.

### 5. Build the project

```bash
mvn clean install
```

### 6. Run the application

```bash
mvn spring-boot:run
```

### 7. Open the application

```text
http://localhost:8080/index
```

---

## 📂 Project Structure

An illustrative structure for the application:

```text
expense-tracker/
│
├── src/
│   └── main/
│       ├── java/
│       │   └── com/example/expensetracker/
│       │       │
│       │       ├── controller/
│       │       │   ├── transactionContro.java
│       │       │   └── methodeControllers.java
│       │       │
│       │       ├── service/
│       │       │   ├── transactionService.java
│       │       │   └── AiService.java
│       │       │
│       │       ├── entity/
│       │       │   └── TransactionEntity.java
│       │       │
│       │       ├── dto/
│       │       │   ├── IncomeDto.java
│       │       │   ├── ExpenseDto.java
│       │       │   └── QueryModel.java
│       │       │
│       │       ├── repository/
│       │       │
│       │       └── ExpenseTrackerApplication.java
│       │
│       └── resources/
│           ├── templates/
│           ├── static/
│           └── application.properties
│
├── pom.xml
└── README.md
```

*The structure above is illustrative; adjust package and class names to match your actual repository.*

---

## 🔐 Security & Configuration

- Keep API keys in environment variables.
- Do not expose sensitive configuration in frontend templates.
- Avoid committing database credentials to version control.
- Validate transaction amounts before saving them.
- Validate available balance before recording expenses.
- Ensure AI tool execution follows backend validation and business rules.

---

## 🎯 Project Objectives

The primary objective of this project is to make personal financial management more accessible and interactive through conversational AI.

It combines traditional financial record management with AI capabilities to reduce manual effort when adding transactions, retrieving financial information, and understanding personal spending.

The project demonstrates practical implementation of:

- Java and Spring Boot application development.
- Database integration using Spring Data JPA and MySQL.
- Server-side rendering using Thymeleaf.
- Generative AI integration using Spring AI.
- Function/tool calling with language models.
- Natural language processing for financial operations.
- Backend business logic and transaction validation.

---

## 🔮 Future Enhancements

- Interactive financial dashboards with charts and graphs.
- Monthly and yearly spending reports.
- Automatic expense categorization.
- Budget creation and budget-limit alerts.
- Savings goals and progress tracking.
- Recurring transaction management.
- Personalized financial insights based on historical spending.
- Export financial reports to PDF and Excel.
- Multi-user support with individual financial accounts.

---

## 👨‍💻 Author

**Ramnivas Prajapati**

Java | Spring Boot | Spring AI | MySQL | Generative AI

---

*This project is developed as a practical exploration of integrating Generative AI and backend business operations to build an intelligent personal finance management application.*
