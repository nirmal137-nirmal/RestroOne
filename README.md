# RestroOne — Restaurant Management System (RMS)

Petpooja-inspired Restaurant Management System built from scratch with a **Layered Architecture**, **Java 21 + Spring Boot**, **MySQL**, and **React** (planned frontend).

## Architecture & Tech Stack

| Layer | Technology | Purpose |
| :--- | :--- | :--- |
| **Presentation** | React or Angular (planned) | Admin dashboard, POS, billing UI |
| **Controller** | Spring Web MVC (`@RestController`) | HTTP request/response handling |
| **Service** | Spring Boot (`@Service`) | Business rules, GST, billing logic |
| **Repository** | Spring Data JPA / Hibernate | Database access via Repository pattern |
| **Database** | MySQL (`restroone`) | Persistent relational storage |
| **Build Tool** | Maven | Dependency management & packaging |

### Package Flow
```text
React (UI) -> Controller -> Service -> Repository -> MySQL
