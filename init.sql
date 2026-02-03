-- Initial database setup for Car Rental System
-- This file will be executed when the MySQL container starts for the first time

-- Create database if it doesn't exist (though docker-compose.yml should handle this)
CREATE DATABASE IF NOT EXISTS RentRabbit;
USE RentRabbit;

-- Optional: Create a non-root user for the application
-- GRANT ALL PRIVILEGES ON RentRabbit.* TO 'rentrabbit'@'%' IDENTIFIED BY 'rentrabbit123';
-- FLUSH PRIVILEGES;

-- Note: Tables will be created automatically by Hibernate
-- You can add any initial data here if needed

-- Example: Insert some sample locations
INSERT IGNORE INTO locations (id, name, address, city, state, zip_code, phone) VALUES
(1, 'Downtown Branch', '123 Main St', 'Springfield', 'IL', '62701', '555-0101'),
(2, 'Airport Branch', '456 Airport Rd', 'Springfield', 'IL', '62702', '555-0102');

-- Example: Insert some sample cars
INSERT IGNORE INTO cars (id, model, make, year, available) VALUES
(1, 'Camry', 'Toyota', 2022, true),
(2, 'Civic', 'Honda', 2021, true),
(3, 'Model 3', 'Tesla', 2023, true),
(4, 'Explorer', 'Ford', 2022, false);