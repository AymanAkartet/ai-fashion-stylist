# AI Fashion Stylist 👔

A backend application for managing a digital wardrobe, organizing outfits, and storing user style preferences and profile information.

Built with **Java 21, Spring Boot, Spring Security, PostgreSQL, and JWT authentication**.

## Project Overview

AI Fashion Stylist is designed to help users manage their clothing items and create personalized outfits.

This repository contains the **backend implementation**. The frontend and AI recommendation component are being handled separately by other team members.

## Technologies

- Java 21
- Spring Boot 4.2.1
- Spring Data JPA
- Spring Security
- JWT Authentication (Nimbus JOSE)
- PostgreSQL
- Flyway Database Migration
- Maven
- Swagger / OpenAPI
- Lombok
- Jakarta Bean Validation

## Features

### 1. Authentication and Security
- User registration and login.
- JWT-based authentication.
- Password hashing with BCrypt.
- Stateless authentication.
- Protected API endpoints.

### 2. Category Management
- Create categories.
- Retrieve all categories.
- Retrieve a category by ID.
- Update categories.
- Delete categories.

### 3. Clothing Management
- Add clothing items to a user's wardrobe.
- Retrieve the authenticated user's clothing items.
- Delete clothing items.
- Associate clothing items with categories.

### 4. Outfit Management
- Create outfits.
- Retrieve the authenticated user's outfits.
- Delete outfits.

### 5. Outfit Items
- Add clothing items to an outfit.
- Retrieve outfit items.
- Remove clothing items from an outfit.
- Prevent duplicate items.
- Validate ownership of outfits and clothing items.

### 6. Style Preferences
- Save preferred clothing styles.
- Save preferred colors.
- Save preferred seasons.
- Retrieve user preferences.

### 7. User Profile
- Store age, height, weight, and gender.
- Validate profile information.
- Retrieve profile information.

## Architecture

The backend follows a layered architecture:

- **Controller:** Handles HTTP requests and responses.
- **Service:** Contains business logic.
- **Repository:** Handles database operations using Spring Data JPA.
- **Entity:** Represents database tables.
- **DTO:** Defines API request and response structures.
- **Config:** Contains security and application configuration.
- **Migration:** Manages database schema changes using Flyway.

## Database

The application uses PostgreSQL.

Flyway manages database migrations.

Initial database tables:

1. users
2. categories
3. clothing_items
4. outfits
5. outfit_items
6. style_preferences
7. profiles

The `flyway_schema_history` table is maintained automatically by Flyway.

## API Documentation

Swagger UI:

`http://localhost:8080/swagger-ui/index.html`

OpenAPI JSON:

`http://localhost:8080/v3/api-docs`

The API supports JWT authorization through the Swagger **Authorize** button.

## Main API Endpoints

| Method | Endpoint | Description |
|---|---|---|
| POST | `/api/auth/register` | Register |
| POST | `/api/auth/login` | Login |
| GET | `/api/auth/me` | Current user |
| GET | `/api/health` | Health check |
| GET / POST | `/api/categories` | List / create categories |
| GET / PUT / DELETE | `/api/categories/{id}` | Manage a category |
| GET / POST | `/api/clothing-items` | List / create clothing |
| DELETE | `/api/clothing-items/{id}` | Delete clothing |
| GET / POST | `/api/outfits` | List / create outfits |
| DELETE | `/api/outfits/{outfitId}` | Delete outfit |
| GET / POST | `/api/outfits/{outfitId}/items` | List / add outfit items |
| DELETE | `/api/outfits/{outfitId}/items/{clothingItemId}` | Remove outfit item |
| GET / PUT | `/api/style-preferences` | Retrieve / save preferences |
| GET / PUT | `/api/profile` | Retrieve / save profile |

Protected endpoints require a valid JWT access token.

## Requirements

- Java 21
- PostgreSQL
- Git

## Installation and Setup

### 1. Clone the repository

```bash
git clone https://github.com/AymanAkartet/ai-fashion-stylist.git
cd ai-fashion-stylist
```

### 2. Create the PostgreSQL database

Create a database named:

```sql
CREATE DATABASE ai_fashion_db;
```

### 3. Configure environment variables

The application uses environment variables for sensitive configuration.

Set the following variables before starting the application:

- `DB_PASSWORD`: PostgreSQL password.
- `APP_JWT_SECRET`: Base64-encoded JWT secret containing at least 32 bytes.

Example PowerShell configuration:

```powershell
$env:DB_PASSWORD = "YOUR_DATABASE_PASSWORD"

$env:APP_JWT_SECRET = [Convert]::ToBase64String(
    [Security.Cryptography.RandomNumberGenerator]::GetBytes(32)
)
```

Use your own database password. Never commit real secrets to GitHub.

### 4. Run the application

On Windows:

```powershell
.\mvnw.cmd spring-boot:run
```

On Linux or macOS:

```bash
./mvnw spring-boot:run
```

Flyway applies the available database migrations automatically.

## Testing

Run the automated tests:

```powershell
.\mvnw.cmd clean test
```

The backend endpoints have also been manually tested using Swagger UI.

**Note:** The current automated test suite contains a Spring application context smoke test. Manual API testing has been performed for the main backend modules.

## Project Scope and Team Responsibilities

This project is developed as a team project with separate responsibilities:

- **Backend:** REST API, database, authentication, security, and business logic.
- **Frontend:** User interface and frontend integration.
- **AI:** AI-based styling and recommendation component.

AI recommendation integration is a separate development task and is not yet included in this backend implementation.

## Author

**Ayman Akartet**

GitHub: [AymanAkartet](https://github.com/AymanAkartet)

Repository: [AI Fashion Stylist](https://github.com/AymanAkartet/ai-fashion-stylist)

---

*Developed as a university software engineering project.*