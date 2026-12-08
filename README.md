# Movie Streaming Web Application

A full-stack movie streaming and management web application built with **Java (Jakarta Servlet / JSP)**, **JDBC**, and **Microsoft SQL Server**, following the **MVC** architecture.

## Key Features

### User Features
- **Authentication & Profile:** Register, login, logout, change password, and view profile details.
- **Movie Discovery:** Browse movies with server-side pagination (`OFFSET / FETCH`), search with live suggestions, and filter by category, format (Movie / Series), release year, country, and Free/VIP status.
- **Movie Detail & Streaming:** View movie metadata, episode selector for series, view count tracking, and embedded video playback.
- **Watchlist & Reviews:** Save favorite movies to a personal watchlist, rate movies (1–5 stars), and leave comments with average rating calculation.
- **VIP / SVIP Membership (VNPay Sandbox):** Upgrade account plans (`VIP` 6 months / `SVIP` 12 months) via VNPay payment gateway integration with HMAC-SHA512 signature verification and order history tracking.

### Admin Features
- **Admin Dashboard:** View system statistics (total movies, accounts, categories), manage user accounts, inspect login history, and monitor/manage VNPay orders.
- **Content Management:** Full CRUD for movies, series episodes, and categories.

## Tech Stack
- **Backend:** Java 17, Jakarta Servlet & JSP, JSTL 2.0, JDBC
- **Frontend:** HTML5, CSS3, JavaScript, JSP
- **Database:** Microsoft SQL Server
- **Server & Build:** Apache Tomcat 10.1, NetBeans / Apache Ant
- **Libraries & Integrations:** `mssql-jdbc-13.2.1.jre11`, `gson-2.8.5`, `jakarta.servlet.jsp.jstl-2.0.0`, VNPay Sandbox API

## Project Structure
```text
├── movitest.sql                 # SQL Server schema & sample seed data
├── build.xml                    # Ant build configuration
├── src/java/
│   ├── controller/              # Servlets (Home, Login, MovieDetail, Admin, VNPay, ...)
│   ├── dal/                     # DBContext, MovieDAO, EpisodeDAO
│   ├── dao/                     # AccountDAO, CategoryDAO, OrderDAO, ReviewDAO, WatchlistDAO
│   ├── model/                   # Entity classes (Account, Movie, Episode, Order, Review, ...)
│   └── com/vnpay/common/        # VNPay configuration & HMAC-SHA512 helpers
└── web/                         # JSP views, CSS assets, header/footer includes
```

## Getting Started

1. **Database Setup**
   - Open SQL Server Management Studio (SSMS) and execute `movitest.sql` to create the `MovieManagementtest` database, tables (`Account`, `Category`, `Movie`, `Episode`, `Review`, `Watchlist`, `Orders`, `LoginHistory`), and sample data.
   - Update your SQL Server credentials (`URL`, `USER`, `PASSWORD`) in `src/java/dal/DBContext.java`.

2. **Libraries & Server**
   - Ensure Apache Tomcat 10.1+ (Jakarta EE 10) is configured.
   - Add the required JAR dependencies (`mssql-jdbc`, `jakarta.servlet.jsp.jstl`, `jakarta.servlet.jsp.jstl-api`, `jaxb-api`, `gson`) to the project classpath / `WEB-INF/lib`.

3. **Run**
   - Build and deploy the project to Tomcat (`Context path: /Movie`).
   - Open `http://localhost:9999/Movie/` (automatically redirects to `/Movie/home`).

