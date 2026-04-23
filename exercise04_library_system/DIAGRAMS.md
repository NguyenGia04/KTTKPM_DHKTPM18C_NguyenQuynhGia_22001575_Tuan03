# Exercise 04: Library Management System Design

## Architecture Overview

The system uses a combination of five design patterns to ensure scalability, flexibility, and proper management.

### 1. Singleton Pattern (Library)
Ensures only one instance of the `Library` exists.

### 2. Factory Method Pattern (Book Creation)
Decouples the library from concrete book types (`PaperBook`, `EBook`, `AudioBook`).

### 3. Strategy Pattern (Search)
Allows dynamic switching of search algorithms (by Title, Author, or Genre).

### 4. Observer Pattern (Notification)
Notifies users or staff when new books are available or loans are updated.

### 5. Decorator Pattern (Borrowing Features)
Adds extra functionality to the borrowing process (like extensions or special versions) without modifying the base classes.

## Design Diagram

```mermaid
classDiagram
    %% Singleton
    class Library {
        -static Library instance
        -List~Book~ books
        -List~Observer~ observers
        -SearchStrategy searchStrategy
        +static getInstance() Library
        +addBook(Book)
        +setSearchStrategy(SearchStrategy)
        +search(String query)
        +attach(Observer)
        +notifyObservers(String message)
    }

    %% Factory Method
    class Book {
        <<abstract>>
        -String title
        -String author
        -String genre
        +displayInfo()*
    }
    class PaperBook { +displayInfo() }
    class EBook { +displayInfo() }
    class AudioBook { +displayInfo() }
    class BookFactory {
        +createBook(String type, String title, String author, String genre) Book
    }

    %% Strategy
    class SearchStrategy {
        <<interface>>
        +search(List~Book~ books, String query) List~Book~
    }
    class SearchByTitle { +search(List~Book~, String) }
    class SearchByAuthor { +search(List~Book~, String) }
    class SearchByGenre { +search(List~Book~, String) }

    %% Observer
    class Observer {
        <<interface>>
        +update(String message)
    }
    class User { +update(String) }

    %% Decorator
    class Borrowable {
        <<interface>>
        +borrow() String
    }
    class SimpleBorrow { +borrow() }
    class BorrowDecorator {
        <<abstract>>
        -Borrowable inner
        +borrow()*
    }
    class LoanExtension { +borrow() }
    class SpecialEdition { +borrow() }

    %% Relationships
    Library --> SearchStrategy
    Library o-- Book
    Library o-- Observer
    Book <|-- PaperBook
    Book <|-- EBook
    Book <|-- AudioBook
    BookFactory ..> Book
    SearchStrategy <|.. SearchByTitle
    SearchStrategy <|.. SearchByAuthor
    SearchStrategy <|.. SearchByGenre
    Observer <|.. User
    Borrowable <|.. SimpleBorrow
    Borrowable <|-- BorrowDecorator
    BorrowDecorator <|-- LoanExtension
    BorrowDecorator <|-- SpecialEdition
    BorrowDecorator o-- Borrowable
```
