# Food Ordering System

A Java-based console application for managing food orders, restaurants, users, and ratings. This system provides a foundation for a food ordering platform with user registration, restaurant management, and order processing capabilities.

## Features

- **User Management**
  - User registration with email validation
  - User login with password authentication
  - Phone number validation (10 digits)
  - Duplicate email checking using stored procedures

- **Restaurant Management**
  - Add new restaurants with details (name, cuisine, location, max orders)
  - Restaurant information stored in database

- **Data Models**
  - Users: User accounts with personal information
  - Restaurants: Restaurant listings with cuisine and location
  - MenuItems: Menu items with descriptions and pricing
  - Orders: Order tracking with status and payment information
  - OrderItems: Individual items within orders
  - Ratings: User ratings for restaurants

## Prerequisites

Before running this project, make sure you have the following installed:

- **Java Development Kit (JDK)** - Version 8 or higher
- **MySQL Server** - For database management
- **MySQL JDBC Driver** - MySQL Connector/J (mysql-connector-java.jar)
- **IDE** - Visual Studio Code, IntelliJ IDEA, or Eclipse (optional but recommended)

## Database Setup

1. **Create the MySQL Database:**
   ```sql
   CREATE DATABASE food_ordering_system;
   ```

2. **Create Required Tables:**
   You'll need to create tables for:
   - `Users` (user_id, name, email, password, phone_number, address)
   - `Restaurants` (restaurant_id, name, cuisine, location, maxorders)
   - `MenuItems` (menu_item_id, restaurant_id, name, description, price)
   - `Orders` (order_id, user_id, restaurant_id, order_date, order_status, total_amount, payment_method)
   - `OrderItems` (order_item_id, order_id, menu_item_id, quantity, price)
   - `Ratings` (user_id, restaurant_id, ratings)

3. **Create Stored Procedure:**
   The system uses a stored procedure `checkPresence` for email validation:
   ```sql
   CREATE PROCEDURE checkPresence(IN email VARCHAR(255), OUT result INT)
   BEGIN
       SELECT COUNT(*) INTO result FROM Users WHERE Users.email = email;
   END;
   ```

4. **Configure Database Connection:**
   Update the database connection string in `FOS.java` if needed:
   ```java
   Connection con = DriverManager.getConnection(
       "jdbc:mysql://localhost:3306/food_ordering_system", 
       "root", 
       "your_password"
   );
   ```

## Installation

1. **Clone or download this repository:**
   ```bash
   git clone <repository-url>
   cd Food_Ordering_System
   ```

2. **Add MySQL JDBC Driver:**
   - Download MySQL Connector/J from [MySQL Official Website](https://dev.mysql.com/downloads/connector/j/)
   - Place the `mysql-connector-java.jar` file in the `lib` folder
   - Add it to your project's classpath

3. **Compile the Java files:**
   ```bash
   javac -cp "lib/mysql-connector-java.jar" src/*.java -d bin
   ```

## Running the Application

1. **Start MySQL Server:**
   Make sure your MySQL server is running on `localhost:3306`

2. **Run the main application:**
   ```bash
   java -cp "bin;lib/mysql-connector-java.jar" FOS
   ```
   (On Linux/Mac, use `:` instead of `;` in the classpath)

3. **Follow the on-screen prompts:**
   - The application will guide you through restaurant registration
   - Uncomment the registration and login code in `FOS.java` to enable user features

## Project Structure

```
Food_Ordering_System/
├── src/
│   ├── FOS.java          # Main application class
│   └── test.java         # Test class for stored procedures
├── bin/                  # Compiled .class files
├── lib/                  # External dependencies (JDBC driver)
└── README.md            # This file
```

## Classes Overview

- **FOS**: Main entry point of the application
- **Users**: Handles user registration and login functionality
- **Restaurants**: Manages restaurant data and operations
- **MenuItems**: Represents menu items with pricing
- **Orders**: Manages order information and status
- **OrderItems**: Represents individual items in an order
- **Ratings**: Handles restaurant ratings by users

## Technologies Used

- **Java**: Core programming language
- **MySQL**: Relational database management system
- **JDBC**: Java Database Connectivity API
- **MySQL Connector/J**: JDBC driver for MySQL

## Configuration

### Database Connection Settings

The default connection settings are:
- **Host**: `localhost`
- **Port**: `3306`
- **Database**: `food_ordering_system`
- **Username**: `root`
- **Password**: (empty by default - update as needed)

Update these in the `DriverManager.getConnection()` calls throughout the code.

## Usage Examples

### Registering a User
Uncomment the registration code in `FOS.java`:
```java
usr.register();
```

### Adding a Restaurant
The current implementation allows adding restaurants:
```java
r.addRestro();
```

## Future Enhancements

The following methods are currently placeholders and can be implemented:
- `Restaurants.displayRestroList()` - Display list of restaurants
- `Restaurants.updateRestro()` - Update restaurant information
- `Restaurants.DeleteRestro()` - Delete restaurant records
- Order placement functionality
- Menu item management
- Rating system implementation

## Troubleshooting

### Common Issues

1. **Connection Error:**
   - Ensure MySQL server is running
   - Verify database name and credentials
   - Check if the database exists

2. **ClassNotFoundException:**
   - Make sure MySQL JDBC driver is in the classpath
   - Verify the JAR file is in the `lib` folder

3. **SQLException:**
   - Check if all required tables exist
   - Verify stored procedures are created
   - Ensure proper SQL syntax in queries

## Contributing

Feel free to contribute to this project by:
- Implementing missing functionality
- Adding new features
- Improving error handling
- Enhancing the user interface
- Adding unit tests

## License

This project is open source and available for educational purposes.

## Author

Developed as a personal project for learning Java and database integration.

---

**Note**: This is a console-based application. For production use, consider adding:
- Input validation and sanitization
- Error handling improvements
- Security enhancements (password hashing, SQL injection prevention)
- GUI or web interface
- Comprehensive testing
