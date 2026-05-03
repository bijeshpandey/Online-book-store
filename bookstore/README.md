# Online Bookstore Management System

Full-stack Spring Boot app with **JWT authentication**, **Thymeleaf UI**, **Spring Security RBAC**, REST APIs, and JPA persistence.

## Features
- 🔐 JWT-based authentication (stored in HttpOnly cookie + localStorage)
- 👥 Role-based access control: `ADMIN` and `CUSTOMER`
- 📚 Book catalog with search
- 🛒 Cart management
- 📦 Order checkout with stock decrement (transactional)
- 🛠️ Admin panel: manage books and view all orders
- 🎨 Clean responsive Thymeleaf UI
- 🧪 JUnit + Mockito unit tests
- 🗄️ H2 (default, in-memory) — flip to MySQL by uncommenting `application.properties`

## Run
```bash
mvn spring-boot:run
```
Open http://localhost:8080

### Demo accounts (auto-seeded)
| Role     | Username | Password |
|----------|----------|----------|
| Admin    | admin    | admin123 |
| Customer | user     | user123  |

## REST API
| Method | URL                          | Auth      | Purpose                |
|--------|------------------------------|-----------|------------------------|
| POST   | /api/auth/register           | Public    | Register customer      |
| POST   | /api/auth/login              | Public    | Login → JWT            |
| POST   | /api/auth/logout             | Auth      | Clear JWT cookie       |
| GET    | /api/books?q=...             | Public    | List/search books      |
| GET    | /api/books/{id}              | Public    | Get book               |
| POST   | /api/books                   | ADMIN     | Create book            |
| PUT    | /api/books/{id}              | ADMIN     | Update book            |
| DELETE | /api/books/{id}              | ADMIN     | Delete book            |
| GET    | /api/cart                    | Auth      | Get my cart            |
| POST   | /api/cart/add?bookId&quantity| Auth      | Add to cart            |
| DELETE | /api/cart/{itemId}           | Auth      | Remove cart item       |
| POST   | /api/orders/checkout         | Auth      | Place order            |
| GET    | /api/orders/me               | Auth      | My orders              |
| GET    | /api/orders                  | ADMIN     | All orders             |

### Auth example
```bash
TOKEN=$(curl -s -X POST http://localhost:8080/api/auth/login \
  -H 'Content-Type: application/json' \
  -d '{"username":"admin","password":"admin123"}' | jq -r .token)

curl http://localhost:8080/api/orders -H "Authorization: Bearer $TOKEN"
```

## Switch to MySQL
Edit `application.properties`, comment H2 block, uncomment MySQL block, set credentials.
