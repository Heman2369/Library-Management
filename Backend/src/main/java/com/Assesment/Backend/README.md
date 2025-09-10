# Library System RESTful API

A simple library management system built with Java 17 and Spring Boot.

## Features

- Register a new borrower
- Register a new book
- List all books
- List available books
- Borrow a book
- Return a book

## Data Models

**Borrower**
- `id`: Long (auto-generated)
- `name`: String
- `email`: String (unique)

**Book**
- `id`: Long (auto-generated)
- `isbn`: String
- `title`: String
- `author`: String
- `available`: Boolean

## API Endpoints

### Register a Borrower
```http
POST /api/borrowers
Content-Type: application/json

{
  "name": "Alice Johnson",
  "email": "alice@example.com"
}
```

### Register a Book
```http
POST /api/books
Content-Type: application/json

{
  "isbn": "978-3-16-148410-0",
  "title": "The Great Gatsby",
  "author": "F. Scott Fitzgerald"
}
```

### List All Books
```http
GET /api/books
```

### List Available Books
```http
GET /api/books/available
```

### Borrow a Book
```http
POST /api/books/{bookId}/borrow/{borrowerId}
```

### Return a Book
```http
POST /api/books/{bookId}/return
```

## How to Run

1. Make sure you have Java 17 and Maven installed.
2. In the project directory, run:
   ```sh
   mvn spring-boot:run
   ```
3. The API will be available at `http://localhost:8080`.

## Assumptions

- Multiple copies of books with the same ISBN are allowed (each has a unique ID).
- Only one borrower can borrow a specific book (by ID) at a time.
- H2 in-memory database is used for simplicity and easy setup.

## Error Handling

- Validation errors return HTTP 400 with a message.
- Trying to borrow an unavailable book returns HTTP 400 with a message.

## Testing

You can use `Invoke-RestMethod` in PowerShell or tools like Postman to interact with the API.

## License

MIT