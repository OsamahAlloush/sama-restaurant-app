# Sama Restaurant

> **Note:** This project idea and architecture are preliminary drafts and may evolve as upcoming lessons and requirements progress.

## Overview
The application is intended to help users and restaurant staff browse menu items, manage orders, view order details/history, and support practical features such as delivery calculation, currency display, or loyalty points.

## Main Resources & Minimum Fields
- **Primary resource (`MenuItem`):**
    - `id` (unique identifier)
    - `name` (dish name)
    - `category` (e.g., main course, drink, dessert)
    - `price` (price)
    - `available` (whether the item is currently available)
- **Order record (`Order` as document):** order reference, timestamp, customer/delivery details, and a snapshot of ordered items/totals at the time of the order.

## Planned Use Cases (Initial)
1. **List menu items:** Display a list of registered menu items.
2. **View item/order details:** Display detailed information for a specific menu item or order.
3. **Create a new item/order:** Register a new menu item or place a new order.

## Database Thoughts (PostgreSQL vs. MongoDB)
I am leaning toward storing orders and their details/timestamps as documents in **MongoDB** (similar to storing battle logs/events as documents), while considering **PostgreSQL** for structured catalog data and clear relational constraints as the domain grows.

## Tech Stack (Current)
- Java 21
- Spring Boot (Gradle)
- Spring Web
- Thymeleaf

## Running Locally
Start the application from IntelliJ IDEA by running the `@SpringBootApplication` `main` method, or from the terminal using Gradle:

```bash
./gradlew bootRun