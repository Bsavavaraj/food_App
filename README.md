# Food Ordering System

A Java 21 Spring Boot food ordering application with JWT-ready authentication, restaurant browsing, food menu management, cart, orders, payments, delivery, reviews, and admin module support.

## Tech Stack
- Java 21
- Spring Boot
- Spring MVC
- Spring Data JPA
- Spring Security
- JWT
- MySQL
- Bootstrap / HTML / CSS / JavaScript

## Features Covered
- User registration, login, profile, password flow foundation
- Restaurant listing, details, rating, search/filter foundation
- Food menu management for owner and customer browsing
- Cart management
- Orders, tracking, and cancel flow
- Dummy payment integration foundation
- Delivery status lifecycle
- Review and rating flow
- Admin management foundation

## Run
1. Configure MySQL in `src/main/resources/application.properties`.
2. Run `mvn spring-boot:run`.
3. Open `http://localhost:8080/`.

## API Overview
- `POST /api/auth/register`
- `POST /api/auth/login`
- `GET /api/user/profile`
- `GET /api/restaurants`
- `GET /api/foods`
- `POST /api/cart/add`
- `POST /api/orders`
- `POST /api/reviews`

## Notes
- The project is scaffolded to be interview-ready and easy to extend.
- JWT and user-context wiring can be tightened further if you want fully authenticated request flows next.
