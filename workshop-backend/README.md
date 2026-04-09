# WorkshopHub — Full Stack Setup Guide

A complete Online Workshop Management Platform built with:
- **Frontend**: React + TypeScript + Vite + TailwindCSS (port 5173)
- **Backend**: Spring Boot 3.2 + MySQL + JWT Security (port 8080)

---

## 📁 Project Structure

```
workshophub/
├── workshop-backend/       ← Spring Boot + MySQL
└── frontend/               ← React + Vite (your original frontend)
```

---

## ⚙️ Prerequisites

| Tool | Version |
|------|---------|
| Java | 17+ |
| Maven | 3.8+ |
| MySQL | 8.0+ |
| Node.js | 18+ |

---

## 🗄️ Step 1 — Set Up MySQL

1. Start your MySQL server
2. Run the init script:
   ```sql
   CREATE DATABASE IF NOT EXISTS workshophub_db
     CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
   ```
   Or just run: `mysql -u root -p < src/main/resources/init.sql`

---

## 🔧 Step 2 — Configure Backend

Edit `src/main/resources/application.properties`:

```properties
spring.datasource.url=jdbc:mysql://localhost:3306/workshophub_db?createDatabaseIfNotExist=true&useSSL=false&serverTimezone=UTC&allowPublicKeyRetrieval=true
spring.datasource.username=root
spring.datasource.password=YOUR_MYSQL_PASSWORD   ← CHANGE THIS
```

---

## 🚀 Step 3 — Run the Backend

```bash
cd workshop-backend
mvn clean install
mvn spring-boot:run
```

Backend starts at **http://localhost:8080**

On first run, the `DataSeeder` automatically creates:

| Role  | Email | Password |
|-------|-------|----------|
| Admin | admin@workshophub.com | admin123 |
| User  | john@example.com | user123 |
| User  | jane@example.com | user123 |

Plus 6 sample workshops with materials and registrations.

---

## 💻 Step 4 — Run the Frontend

```bash
cd frontend
npm install
npm run dev
```

Frontend starts at **http://localhost:5173**

---

## 🔗 API Endpoints

### Auth
| Method | URL | Access | Description |
|--------|-----|--------|-------------|
| POST | /api/auth/register | Public | Register new user |
| POST | /api/auth/login | Public | Login, returns JWT |

### Workshops
| Method | URL | Access | Description |
|--------|-----|--------|-------------|
| GET | /api/workshops | Public | List all (filterable) |
| GET | /api/workshops/{id} | Public | Get one |
| POST | /api/workshops | Admin | Create |
| PUT | /api/workshops/{id} | Admin | Update |
| DELETE | /api/workshops/{id} | Admin | Delete |

### Registrations
| Method | URL | Access | Description |
|--------|-----|--------|-------------|
| POST | /api/registrations/workshop/{id} | User | Register for workshop |
| DELETE | /api/registrations/workshop/{id} | User | Cancel registration |
| GET | /api/registrations/me | User | My registrations |
| GET | /api/registrations | Admin | All registrations |

### Materials
| Method | URL | Access | Description |
|--------|-----|--------|-------------|
| GET | /api/materials/workshop/{id} | Public | Get workshop materials |
| POST | /api/materials/workshop/{id} | Admin | Add material |
| DELETE | /api/materials/{id} | Admin | Delete material |

### Admin
| Method | URL | Access | Description |
|--------|-----|--------|-------------|
| GET | /api/admin/stats | Admin | Dashboard stats |

---

## 🔐 Authentication Flow

1. User logs in → backend returns **JWT token**
2. Token stored in `localStorage`
3. All authenticated requests send `Authorization: Bearer <token>` header
4. Token expires after **24 hours**

---

## 🛠️ Query Parameters for GET /api/workshops

```
GET /api/workshops?search=react&category=Web+Development&level=Advanced&status=upcoming
```

---

## 🔄 CORS Configuration

The backend allows requests from:
- `http://localhost:5173` (Vite dev)
- `http://localhost:3000`
- `http://localhost:4173` (Vite preview)

To add more origins, edit `application.properties`:
```properties
app.cors.allowed-origins=http://localhost:5173,https://yourdomain.com
```

---

## 🗃️ Database Schema

```
users          → id, email, name, password, role, created_at
workshops      → id, title, description, instructor, category, level,
                 duration, schedule_date, schedule_time, max_participants,
                 current_participants, status, image_url, created_at
materials      → id, name, type, url, uploaded_at, workshop_id
registrations  → id, workshop_id, user_id, registered_at, status
```

---

## ❗ Troubleshooting

**MySQL connection refused**
→ Check MySQL is running: `sudo systemctl start mysql`

**Port 8080 already in use**
→ Change `server.port=8081` in `application.properties` and update frontend `BASE_URL`

**CORS errors in browser**
→ Ensure backend is running and `app.cors.allowed-origins` includes your frontend URL

**"Access Denied" on admin endpoints**
→ Log in with `admin@workshophub.com / admin123`
