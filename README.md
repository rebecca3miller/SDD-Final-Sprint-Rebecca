# Final Sprint - Order and Inventory Management System

## About My Project

For my final sprint, I created an order and inventory management
system using Java, Spring Boot and PostgreSQL.

The main purpose of my project is to manage customers, products
and orders while also keeping track of how much stock is
available for each product.

I also used a binary search tree to sort orders based on
their priority levels.

## Technologies Used

- Java 21
- Spring Boot
- PostgreSQL
- Maven
- JUnit
- Mockito
- Postman
- GitHub Actions
- IntelliJ IDEA

## Main Features

### Customers

- Add and manage customers
- View customer information
- Store customers in the database

### Products

- Add and manage products
- View all products
- Keep track of product prices and stock
- Sort products by price and stock

### Orders

- Create and manage orders
- Assign priority levels to orders
- View orders based on their priority
- Find the highest and lowest priority levels

### Order Items

- Add products to an order
- Reduce the stock when a product is ordered
- Prevent customers from ordering more than what is in stock
- Check for invalid quantities
- Return error messages for invalid requests

## Binary Search Tree

For the data structures part of my project, I created a
binary search tree using my OrderNode and OrderBST classes.

I used the priority level of each order to determine where
it should be placed in the tree.

### BST Methods

- insert() - Adds an order to the tree
- inorder() - Displays orders from lowest to highest priority level
- findHighest() - Finds the highest priority level
- findLowest() - Finds the lowest priority level

I also made sure the tree could handle duplicate priority
levels and empty trees.

## Database

For my database, I used PostgreSQL and connected it to my
Spring Boot application.

### Entities

- Customer
- Product
- Order
- OrderItem

I used repositories, services and controllers to separate
the different parts of my application and keep my code
organized.

I also used an environment variable for my database password
so that my password would not be uploaded to GitHub.

## Inventory Management

One of the main features I worked on was making sure the
stock updates when an order item is added.

For example, if a product has 5 items in stock and a customer
orders 2, the stock will automatically go down to 3.

I also added validation so that an order cannot go through
if there is not enough stock or if the quantity is invalid.

## How to Run My Project

1. Clone my GitHub repository.
2. Open the project in IntelliJ.
3. Create a PostgreSQL database called finalsprint.
4. Set up the DB_PASSWORD environment variable.
5. Run the Spring Boot application.
6. Open Postman to test the endpoints.

The application runs on:

http://localhost:8080

## Postman Testing

I used Postman throughout my project to make sure my
endpoints were working properly.

I tested adding and retrieving data, sorting products,
creating orders, reducing stock and checking that invalid
requests returned errors.

## Unit Testing

I created unit tests using JUnit and Mockito to make sure
my binary search tree and order item service were working
the way I wanted them to.

### Binary Search Tree Tests

- Adding one order
- Adding multiple orders
- Inorder traversal
- Finding the highest priority level
- Finding the lowest priority level
- Checking an empty tree
- Checking duplicate priority levels

### Order Item Service Tests

- Saving an order item
- Reducing stock
- Checking if a product is out of stock
- Checking negative quantities
- Checking zero quantities

### Maven Test Results

I ran all of my tests using Maven and received the
following results:

- Tests run: 13
- Tests passed: 13
- Failures: 0
- Errors: 0
- Skipped: 0
- BUILD SUCCESS

To run the tests on Windows:

```powershell
.\mvnw.cmd clean test
```

## GitHub Actions

I added GitHub Actions to automatically run my Maven tests
when I push changes or create a pull request for the main
branch.

I also included a temporary PostgreSQL database in my
workflow so that the application can connect to a database
while running the tests.

## Challenges I Had

One of the issues I ran into was getting all of my Maven
tests to pass because Maven was not accessing my database
password.

I fixed this by setting the environment variable in my
terminal and running the tests again. After fixing this,
all 13 of my tests passed successfully.

## What I Learned

Throughout this project, I got more comfortable working
with Spring Boot and connecting my Java code to a database.

I also got a better understanding of binary search trees
and how they can be used in an actual application.

This project helped me get more practice with testing,
error handling, validation and keeping my code organized.

## Screenshots

### PostgreSQL Database
<img width="5712" height="4284" alt="image" src="https://github.com/user-attachments/assets/eef301ff-29bd-4c32-8198-5298c83e9bdc" />

### Postman Endpoints
<img width="4032" height="3024" alt="image" src="https://github.com/user-attachments/assets/d611d841-02f4-4d3e-934f-914ef6d00001" />
<img width="4032" height="3024" alt="image" src="https://github.com/user-attachments/assets/c1b8d96d-8607-4911-a135-8268df38b27d" />
<img width="4032" height="3024" alt="image" src="https://github.com/user-attachments/assets/b151902c-9689-46ec-8d63-90464be7e942" />
<img width="4032" height="3024" alt="image" src="https://github.com/user-attachments/assets/edfeb07b-dd0a-4e05-87f7-a156eeccad92" />
<img width="4032" height="3024" alt="image" src="https://github.com/user-attachments/assets/25e1bddb-0a74-4e11-9065-227db0a96762" />

### Binary Search Tree
<img width="4032" height="3024" alt="image" src="https://github.com/user-attachments/assets/9393d4b7-f531-49c7-a0fd-a4ad595bceb4" />
<img width="4032" height="3024" alt="image" src="https://github.com/user-attachments/assets/93fc1bad-e854-4b28-9cbb-0e3df4d1f18e" />
<img width="4032" height="3024" alt="image" src="https://github.com/user-attachments/assets/0e58e1d0-73c2-4281-8b00-ccd6256bb363" />

### Out of Stock Validation
<img width="4032" height="3024" alt="image" src="https://github.com/user-attachments/assets/1309927f-c156-4219-acea-a25cde579d0b" />

### JUnit Tests
<img width="4032" height="3024" alt="image" src="https://github.com/user-attachments/assets/092f09fb-f5ac-4290-807d-b08ecf829e03" />
<img width="4032" height="3024" alt="image" src="https://github.com/user-attachments/assets/a338fb2a-3d8e-4df1-8207-a9137fbbe9a9" />

### Maven Build Success
<img width="5712" height="4284" alt="image" src="https://github.com/user-attachments/assets/189a6aea-7500-4d6c-887f-ad5317404be0" />

### GitHub Actions
<img width="4032" height="3024" alt="image" src="https://github.com/user-attachments/assets/c90d2479-20ed-4539-a9ad-48001e1dd591" />

## Author

Rebecca Miller
