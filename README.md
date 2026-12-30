# UNEPH Library Management

A web application that helps library staff manage books, members, loans and reservations, built with **Java Servlets, JSP and MySQL**.

I built it in 2022 as the final project for my JSP course, using the library of the Episcopal University of Haiti (UNEPH) as the setting. It uses no application framework: routing, sessions, database access and page rendering are written directly on the Servlet API and JDBC.

![Dashboard with library totals, top authors and books per category](docs/screenshots/dashboard.png)

## Features

- **Dashboard:** totals for members, books, authors and categories, plus loans per author
- **Books and members:** add, edit, search and sort records
- **Loans:** lend a book, see the days left or an overdue badge, and record its return, with stock updated each time
- **Reservations:** reserve a book that is out of stock
- **PDF reports:** export the book, member, loan and reservation lists
- **User accounts:** login with *standard* and *administrator* roles

### Lending rules

The action offered for each book depends on the copies in stock:

| Copies in stock | Action |
|---|---|
| 10 or more | Can be lent |
| 1 to 9 | On-site use only |
| 0 | Can be reserved |

A loan must last between 2 and 15 days, and the borrower must be a registered member.

## Screenshots

| Lending and reservations | Book catalogue |
|---|---|
| ![Book list with Lend and Reserve buttons](docs/screenshots/lending.png) | ![Searchable book table](docs/screenshots/books.png) |

| Current loans | PDF report |
|---|---|
| ![Loan list with days left and an overdue badge](docs/screenshots/loans.png) | ![Book list exported as a PDF](docs/screenshots/report.png) |

![Login page](docs/screenshots/login.png)

## Run it

You need Docker (Docker Desktop or OrbStack).

```bash
git clone https://github.com/peterjp001/library-management.git
cd library-management
docker compose up --build
```

Open <http://localhost:8080/biblio/> and log in with `admin` / `admin`. The database is created with sample data; allow MySQL up to a minute on the first start.

## How it works

The application follows the MVC pattern, with a separate data access layer:

```mermaid
flowchart LR
    B[Browser] -->|request| S[Servlets<br/>controllers]
    S --> D[DAO classes<br/>JDBC]
    D --> M[(MySQL)]
    S -->|forward| J[JSP + JSTL<br/>views]
    J -->|HTML| B
    S --> P[iText<br/>PDF reports]
    P -->|PDF| B
```

| Folder | Contents |
|---|---|
| [`servlets/`](src/main/java/com/biblio/servlets) | Handle requests, validate input, choose the page |
| [`dao/`](src/main/java/com/biblio/dao) | SQL queries, using prepared statements |
| [`model/`](src/main/java/com/biblio/model) | `Book`, `Member`, `Loan`, `Reservation`, `User` |
| [`report/`](src/main/java/com/biblio/report) | PDF generation |
| [`webapp/`](src/main/webapp) | JSP pages and shared layout |
| [`database/`](database) | Schema and sample data |

**Built with:** Java 17, Servlets, JSP, JSTL, JDBC, MySQL, Tomcat 9, iText 7, Bootstrap 5, DataTables, Docker

## What I practised

- Structuring a web application in layers without a framework
- Handling the full request cycle: forms, validation, sessions and redirects
- Designing a relational schema and querying it with joins and aggregates
- Turning real library rules into application logic
- Generating PDF documents on the server

## What I would improve

This is a course project, not production software. My next steps would be to:

- Hash passwords, which are currently stored as plain text
- Enforce login and roles on the server with a servlet filter, not only in the page layout
- Check stock on the server and update loans and stock in one transaction
- Add foreign keys, automated tests and a Maven build
- Rank the "Top Books" list by loans and finish the statistics page

## Author

[@peterjp001](https://github.com/peterjp001) on GitHub
