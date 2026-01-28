# J2EE Book Management Application

## Overview
A Java console application for managing books. It's a simple CRUD (Create, Read, Update, Delete) system for book management written in Vietnamese.

## Project Structure
- `src/Bai1/` - Source code directory
  - `Main.java` - Main application entry point with menu system
  - `Book.java` - Book entity class with properties (id, title, author, price)
- `build.xml` - Apache Ant build configuration
- `nbproject/` - NetBeans project configuration
- `out/` - Compiled class files (generated)

## Running the Application
The application compiles and runs with:
```bash
mkdir -p out && javac -d out src/Bai1/*.java && java -cp out Bai1.Main
```

## Requirements
- Java 17 or higher

## Features
1. Add a book
2. Delete a book
3. Modify a book
4. Display all books
5. Filter books containing "Lập trình" (Programming) in title
6. Get books by max price
7. Search by author
0. Exit
