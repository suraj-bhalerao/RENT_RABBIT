# Car Rental System

A comprehensive Spring Boot application for managing car rentals, built with modern Java technologies.

## Features

- **User Management**: Register, authenticate, and manage user accounts
- **Car Inventory**: Manage fleet of rental cars with details like make, model, year, and availability
- **Location Management**: Handle multiple pickup/drop-off locations
- **Reservation System**: Book cars for specific dates and locations
- **Payment Processing**: Secure payment information handling
- **Invoice Generation**: Automated invoice creation for completed rentals
- **Review System**: Customer reviews and ratings for cars and service
- **Discount Management**: Apply promotional discounts to reservations
- **JWT Authentication**: Secure API endpoints with JSON Web Tokens

## Technology Stack

- **Backend**: Spring Boot 3.2.0
- **Database**: MySQL 8
- **ORM**: Spring Data JPA with Hibernate
- **Security**: Spring Security with JWT
- **Validation**: Bean Validation (JSR-303)
- **Build Tool**: Maven
- **Java Version**: 17

## Prerequisites

- Java 17 or higher
- MySQL 8.0 or higher
- Maven 3.6+

## Installation & Setup

1. **Clone the repository**
   ```bash
   git clone <repository-url>
   cd CarRentalSystem
   ```

2. **Database Setup**
   - Create a MySQL database named `RentRabbit`
   - Update database credentials in `src/main/resources/application.properties` if needed

3. **Build the application**
   ```bash
   ./mvnw clean install
   ```

4. **Run the application**
   ```bash
   ./mvnw spring-boot:run
   ```

The application will start on `http://localhost:8080`

## API Endpoints

### Authentication
- `POST /api/auth/login` - User login
- `POST /api/auth/register` - User registration

### Cars
- `GET /api/cars` - Get all cars
- `GET /api/cars/{id}` - Get car by ID
- `POST /api/cars` - Add new car
- `PUT /api/cars/{id}` - Update car
- `DELETE /api/cars/{id}` - Delete car

### Reservations
- `GET /api/reservations` - Get user reservations
- `POST /api/reservations` - Create reservation
- `PUT /api/reservations/{id}` - Update reservation
- `DELETE /api/reservations/{id}` - Cancel reservation

### Users
- `GET /api/users/{id}` - Get user profile
- `PUT /api/users/{id}` - Update user profile

### Locations
- `GET /api/locations` - Get all locations
- `POST /api/locations` - Add location

### Reviews
- `GET /api/reviews/car/{carId}` - Get reviews for a car
- `POST /api/reviews` - Add review

### Payments
- `POST /api/payments` - Process payment
- `GET /api/payments/{id}` - Get payment details

### Invoices
- `GET /api/invoices/{reservationId}` - Get invoice for reservation

## Database Schema

The application uses the following main entities:
- `User` - System users
- `Car` - Rental vehicles
- `Location` - Pickup/drop-off locations
- `Reservation` - Booking records
- `PaymentInfo` - Payment details
- `Invoice` - Billing records
- `Review` - Customer feedback
- `Discount` - Promotional offers

## Testing

Run tests with:
```bash
./mvnw test
```

## Contributing

1. Fork the repository
2. Create a feature branch
3. Commit your changes
4. Push to the branch
5. Create a Pull Request

## License

This project is licensed under the MIT License.
## Repository Notes

- Last reviewed: 2026-02-20
- Scope: learning and practice focused implementation
- Suggested next update: add setup/run steps for new contributors

