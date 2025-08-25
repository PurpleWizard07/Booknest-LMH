# BookNest Library Management System

A comprehensive Java-based library management system that demonstrates object-oriented programming principles and follows the repository pattern architecture.

## 🚀 Features

- **Book Management**: Add, list, search, update, and delete books
- **Member Management**: Manage library members with different types (Student, Faculty, Regular)
- **Lending System**: Issue and return books with automatic fine calculation
- **CSV Export**: Export book catalog to CSV files
- **Database Integration**: MySQL backend with proper connection handling
- **Input Validation**: Comprehensive validation for all user inputs
- **Fine Calculation**: Automatic late return penalty calculation (₹5 per day)

## 🏗️ Architecture

### Design Patterns
- **Repository Pattern**: Clean separation of data access logic
- **Strategy Pattern**: Different member types with varying permissions
- **Factory Pattern**: Member creation based on type

### Object-Oriented Principles
- **Abstraction**: Abstract Member class with concrete implementations
- **Encapsulation**: Private fields with controlled access
- **Inheritance**: Student, Faculty, RegularMember extend Member
- **Polymorphism**: Different member types with varying behaviors

## 🛠️ Technology Stack

- **Java**: 17+
- **Maven**: Build tool and dependency management
- **MySQL**: Database backend
- **JUnit 5**: Testing framework

## 📋 Prerequisites

- Java 17 or higher
- MySQL 8.0 or higher
- Maven 3.6 or higher

## 🚀 Quick Start

### 1. Clone the Repository
```bash
git clone <repository-url>
cd BookNest-LMH-main
```

### 2. Set Up Database
```bash
# Start MySQL service
# Create database and tables
mysql -u root -p < setup_database.sql
```

### 3. Configure Database Connection
Create a `database.properties` file in `src/main/resources/` or set environment variables:

```properties
# Option 1: Properties file
db.url=jdbc:mysql://localhost:3306/booknest
db.username=your_username
db.password=your_password

# Option 2: Environment variables
export DB_URL=jdbc:mysql://localhost:3306/booknest
export DB_USERNAME=your_username
export DB_PASSWORD=your_password
```

### 4. Build and Run
```bash
# Build the project
mvn clean compile

# Run the application
mvn exec:java -Dexec.mainClass="com.booknest.App"

# Or run the JAR file
mvn package
java -jar target/booknest-1.0-SNAPSHOT.jar
```

## 📚 Usage

### Main Menu Options
1. **Add Book**: Add new books to the library
2. **List Books**: View all available books
3. **Add Member**: Register new library members
4. **List Members**: View all registered members
5. **Issue Book**: Lend books to members
6. **Return Book**: Process book returns and calculate fines
7. **Export Books to CSV**: Export book catalog
0. **Exit**: Close the application

### Member Types
- **Student**: Can borrow up to 5 books
- **Faculty**: Can borrow up to 10 books
- **Regular Member**: Standard borrowing privileges

## 🗄️ Database Schema

### Books Table
```sql
CREATE TABLE books (
    isbn VARCHAR(20) PRIMARY KEY,
    title VARCHAR(255) NOT NULL,
    author VARCHAR(255) NOT NULL
);
```

### Members Table
```sql
CREATE TABLE members (
    id VARCHAR(50) PRIMARY KEY,
    name VARCHAR(255) NOT NULL,
    email VARCHAR(255) NOT NULL,
    member_type VARCHAR(20) NOT NULL DEFAULT 'REGULAR'
);
```

### Issue Records Table
```sql
CREATE TABLE issue_records (
    id INT AUTO_INCREMENT PRIMARY KEY,
    book_isbn VARCHAR(20) NOT NULL,
    member_id VARCHAR(50) NOT NULL,
    issue_date DATE NOT NULL,
    due_date DATE NOT NULL,
    return_date DATE NULL,
    fine_amount DECIMAL(10,2) DEFAULT 0,
    FOREIGN KEY (book_isbn) REFERENCES books(isbn),
    FOREIGN KEY (member_id) REFERENCES members(id)
);
```

## 🧪 Testing

```bash
# Run all tests
mvn test

# Run specific test class
mvn test -Dtest=AppTest
```

## 🔧 Configuration

### Database Configuration
The system supports multiple configuration methods (in order of priority):
1. Environment variables
2. System properties
3. Properties file (`src/main/resources/database.properties`)

### Environment Variables
- `DB_URL`: Database connection URL
- `DB_USERNAME`: Database username
- `DB_PASSWORD`: Database password
- `DB_MAXPOOLSIZE`: Connection pool size (default: 10)
- `DB_CONNECTIONTIMEOUT`: Connection timeout in milliseconds (default: 30000)

## 🚧 Known Issues & Limitations

- Currently supports only MySQL database
- No user authentication system
- Limited reporting capabilities
- No book reservation system

## 🚀 Future Enhancements

- [ ] Web-based user interface
- [ ] User authentication and authorization
- [ ] Book reservation system
- [ ] Advanced reporting and analytics
- [ ] Email notifications
- [ ] Mobile application
- [ ] Support for multiple database types
- [ ] RESTful API endpoints

## 🤝 Contributing

1. Fork the repository
2. Create a feature branch
3. Make your changes
4. Add tests for new functionality
5. Submit a pull request

## 📄 License

This project is licensed under the MIT License - see the LICENSE file for details.

## 👥 Authors

- **BookNest Team** - Initial work

## 🙏 Acknowledgments

- Java community for excellent documentation
- MySQL team for robust database system
- Maven community for build tool excellence
