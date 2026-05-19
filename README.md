Bookstore CRUD Project (Spring Boot)

By: [M k Satya] Course: B.Tech CSE (3rd Year)
Project Description

This is my project for the internship task. I’ve built a REST API for a bookstore where you can add, view, update, and delete books from a database. I used Spring Boot because it handles most of the configuration automatically, and I used IntelliJ for the development.
How I built this:

    Setup: Used Spring Initializr with Maven, Spring Web, JPA, and H2 database.

    Logic: I didn't just put everything in one file. I split it into a Controller, a Service, and a Repository so the code stays clean.

    Database: Used H2 (In-memory) so you don't need to install MySQL to run this. It creates the table automatically when the app starts.

The API Endpoints (Tested in Postman)

I used /api/v1/books as the base URL to make it look professional.

    POST /api/v1/books/add: Used this to add book details like Title, Author, ISBN, and Price.

    GET /api/v1/books: Used this to check if the data was actually saved.

    PUT /api/v1/books/{id}: Used this to update a book's price or title using its ID.

    DELETE /api/v1/books/{id}: Used this to remove a book.

Screenshots

(I have attached the Postman screenshots showing 200 OK for all the above operations in my final report folder.)
Tech I Used:

    Java 21 (JDK)

    Spring Boot 3.4.x

    IntelliJ IDEA (Community Edition)

    Postman (For testing the endpoints)

    Maven (For managing dependencies)

How to Run:

    Open the folder in IntelliJ.

    Wait for Maven to download the dependencies (takes a few minutes).

    Run the DemoApplication.java file.

    Open Postman and test the URLs at localhost:8080.

Challenges I Faced:

    Initially got some 404 Not Found errors because my URL mapping in Postman didn't match the Controller code.

    Had some issues with the setId method in the Book class while trying to get the PUT method to work, but fixed it by adding the proper setter.