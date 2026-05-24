 **Library Management System**

A full-stack web application built with **Spring Boot** that allows librarians and administrators to manage books, authors, members, and borrowing records — all from a clean, browser-based dashboard.

---

* Features

 *Authentication & Authorization
- User **registration** and **login** with secure BCrypt password hashing
- Role-based access: **ROLE_ADMIN** and **ROLE_USER**
- Spring Security integration with a custom login page
- Session-based authentication with a protected dashboard

 *User Management
- Register new users with personal details (first name, last name, email, username, password)
- Assign roles (Admin or User) during registration
- Store address details (city, country, street)
- Update and delete user accounts

 *Author Management
- Add authors with first name, last name, and bio
- View a full list of all registered authors
- Edit or delete existing author records
- Authors are linked to books via a many-to-many relationship

* Book Management
- Add books with title, ISBN, description, publish year, and cover image
- Assign **multiple authors** to a single book
- Assign **multiple categories** to a single book
- View the full book list
- Prevent duplicate borrowing of the same book

* Category Management
- Add and manage book categories (e.g., Fiction, Science, History)
- Edit and delete categories
- Categories are linked to books in a many-to-many relationship

 *Member Management
- Register library members with first name, last name, email, and phone number
- Membership date is recorded automatically
- View, edit, and delete member records

 *Borrow & Return System
- Issue a book to a member with automatic **14-day due date**
- Track borrow date, due date, return date, and status (BORROWED / RETURNED)
- Prevent a book from being borrowed if it is already checked out
- **Auto-calculate late fines**: $5.00 per day overdue upon return
- View all borrow records in one list

* Automated Email Reminders
- A scheduled job runs **every day at 9:00 AM** to check for books nearing or past their due date
- Sends automatic email reminders to members via Gmail SMTP
- Configured with Spring Mail and TLS

* Docker Support
- Multi-stage Dockerfile included for containerized deployment
- Build with Maven, run with Eclipse Temurin JDK 21
- Exposes port **8080**

---

* Technologies Used

| Layer | Technology |
|---|---|
| Language | Java 21 |
| Framework | Spring Boot 4.0.6 |
| Security | Spring Security (BCrypt) |
| ORM / Database | Spring Data JPA + Hibernate |
| Database | MySQL (Railway cloud-hosted) |
| Template Engine | Thymeleaf |
| Frontend | Bootstrap 5.3 |
| Email | Spring Boot Mail (Gmail SMTP) |
| Scheduling | Spring `@Scheduled` |
| Object Mapping | ModelMapper 3.2.0 |
| Build Tool | Maven (with Maven Wrapper) |
| Containerization | Docker (multi-stage build) |
| IDE | Eclipse (Spring Tool Suite) |

---

* Project Structure

```
LibraryManagementSystem/
├── src/
│   └── main/
│       ├── java/com/librarymanagement/
│       │   ├── config/          # Spring Security & App config
│       │   ├── controller/      # Web controllers (Author, Book, Member, Borrow, Category, User)
│       │   ├── dto/             # Data Transfer Objects (request/response)
│       │   ├── model/           # JPA Entities (User, Book, Author, Member, BorrowBook, Category)
│       │   ├── repository/      # Spring Data JPA repositories
│       │   ├── scheduler/       # Daily due-date reminder scheduler
│       │   ├── service/         # Service interfaces
│       │   ├── serviceImp/      # Service implementations
│       │   └── utils/           # Mail utilities
│       └── resources/
│           ├── templates/       # Thymeleaf HTML templates
│           │   ├── Author/
│           │   ├── Book/
│           │   ├── Borrow/
│           │   ├── Cateogry/
│           │   ├── Login/
│           │   └── Member/
│           └── application.properties
├── Dockerfile
└── pom.xml
```

---

* Prerequisites

Before running the application, make sure you have:

- **Java 21** or later installed
- **Maven 3.9+** installed (or use the included `mvnw` wrapper)
- A running **MySQL** database instance
- A **Gmail account** with an App Password for email reminders (optional)
- **Docker** (optional, for containerized deployment)

---

## 🏁 How to Use the Application

### Step 1 — Register an Account

1. Open your browser and go to `http://localhost:8080/register`
2. Fill in the registration form:
   - **First Name** and **Last Name**
   - **Email** address
   - **Username** (used for login)
   - **Password**
   - **Role** — select `ROLE_ADMIN` for full access, or `ROLE_USER` for limited access
   - **Address** — city, country, and street
3. Click **Register**
4. You will be redirected to the login page

---

### Step 2 — Log In

1. Go to `http://localhost:8080/getLogin`
2. Enter your **username** and **password**
3. Click **Login** — you will land on the **Dashboard**

---

### Step 3 — Add Supporting Data (Authors & Categories First)

>  **Important:** Add Authors and Categories before adding Books, because Books require them to be linked.

#### Add an Author
1. From the Dashboard, click **Add Author** (or go to `/addAuthor`)
2. Enter the author's first name, last name, and a short bio
3. Click **Save** — the author is now available to assign to books

#### Add a Category
1. From the Dashboard, click **Add Category** (or go to `/addCateogry`)
2. Enter a category name (e.g., "Fiction", "Science", "History")
3. Click **Save**

---

### Step 4 — Add Books

1. From the Dashboard, click **Add Book** (or go to `/addBooks`)
2. Fill in the book details:
   - **Title**
   - **ISBN** — unique identifier for the book
   - **Description**
   - **Publish Year**
   - **Cover Image** (URL or filename)
   - **Author(s)** — select one or more from the dropdown
   - **Category / Categories** — select one or more
3. Click **Save**

---

### Step 5 — Add Members

Library members are the people who can borrow books.

1. From the Dashboard, click **Add Member** (or go to `/addMember`)
2. Fill in the member details:
   - **First Name** and **Last Name**
   - **Email** address (used for overdue reminders)
   - **Phone Number**
   - **Membership Date**
3. Click **Save**

---

### Step 6 — Borrow a Book

1. From the Dashboard, click **Borrow Book** (or go to `/borrowBook`)
2. Select the **Book** to borrow from the dropdown
3. Select the **Member** who is borrowing it
4. Click **Borrow** — the system will:
   - Set the borrow date to **today**
   - Set the due date to **14 days from today**
   - Set the status to **BORROWED**
5. If the book is already borrowed, an error message will be shown

---

### Step 7 — Return a Book

1. From the Dashboard, click **Borrow List** (or go to `/borrowList`)
2. Find the borrow record and click **Return**
3. The system will:
   - Record today as the **return date**
   - Calculate any **late fine** (NPR/$ 5.00 per day overdue)
   - Update the status to **RETURNED**

---

### Step 8 — Edit or Delete Records

All lists (Authors, Books, Members, Categories, Borrow Records) have **Edit** and **Delete** buttons for managing existing data directly from the list view.

---

 Automated Email Reminders

The application automatically sends email reminders at **9:00 AM every day** to members whose books are due soon or already overdue. No manual action is required — this runs in the background via Spring Scheduler.

---

 Running with Docker

```bash
# Build the Docker image
docker build -t library-management-system .

# Run the container
docker run -p 8080:8080 library-management-system
```

The app will be accessible at `http://localhost:8080`

---

 Database Configuration

Update `src/main/resources/application.properties` with your MySQL connection details:

```properties
spring.datasource.url=jdbc:mysql://YOUR_HOST:PORT/YOUR_DB?createDatabaseIfNotExist=true
spring.datasource.username=YOUR_USERNAME
spring.datasource.password=YOUR_PASSWORD
spring.jpa.hibernate.ddl-auto=update
```

---

 Email Configuration

To enable automated reminders, configure your Gmail App Password in `application.properties`:

```properties
spring.mail.host=smtp.gmail.com
spring.mail.port=587
spring.mail.username=your-email@gmail.com
spring.mail.password=your-app-password
spring.mail.properties.mail.smtp.starttls.enable=true
```

---

 Key API Endpoints (Web Routes)

| Route | Description |
|---|---|
| `/register` | Registration page |
| `/getLogin` | Login page |
| `/dashboard` | Main dashboard |
| `/addAuthor` | Add a new author |
| `/getAuthorList` | View all authors |
| `/addBooks` | Add a new book |
| `/getBookDetails` | View all books |
| `/addCateogry` | Add a category |
| `/getCategoryList` | View all categories |
| `/addMember` | Add a library member |
| `/memberList` | View all members |
| `/borrowBook` | Borrow a book |
| `/borrowList` | View all borrow records |

---

