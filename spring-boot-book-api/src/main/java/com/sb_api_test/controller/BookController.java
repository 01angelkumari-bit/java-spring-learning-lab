package com.sb_api_test.controller;

import com.sb_api_test.entities.Book;
import com.sb_api_test.service.BookService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/books")
public class BookController {

    private BookService bookService;

    public BookController(BookService bookService) {
        this.bookService = bookService;
    }

    // =========================================================
    // 1. GET ALL BOOKS
    // GET http://localhost:8080/books
    // =========================================================

    @GetMapping
    public ResponseEntity<List<Book>> getAllBooks() {

        try {

            List<Book> books = bookService.getAllBooks();

            return ResponseEntity.ok(books);

        } catch (Exception e) {

            e.printStackTrace();

            return ResponseEntity.internalServerError().build();
        }
    }


    // =========================================================
    // 2. GET BOOK BY ID
    // GET http://localhost:8080/books/1
    // =========================================================

    @GetMapping("/{id}")
    public ResponseEntity<Book> getBook(@PathVariable int id) {

        try {

            Book book = bookService.getBook(id);

            if (book != null) {

                return ResponseEntity.ok(book);
            }

            return ResponseEntity.notFound().build();

        } catch (Exception e) {

            e.printStackTrace();

            return ResponseEntity.internalServerError().build();
        }
    }


    // =========================================================
    // 3. ADD BOOK
    // POST http://localhost:8080/books
    // =========================================================

    @PostMapping
    public ResponseEntity<Book> addBook(@RequestBody Book book) {

        try {

            Book savedBook = bookService.addBook(book);

            return ResponseEntity
                    .status(201)
                    .body(savedBook);

        } catch (Exception e) {

            e.printStackTrace();

            return ResponseEntity.internalServerError().build();
        }
    }


    // =========================================================
    // 4. UPDATE BOOK
    // PUT http://localhost:8080/books/1
    // =========================================================

    @PutMapping("/{id}")
    public ResponseEntity<Book> updateBook(
            @PathVariable int id,
            @RequestBody Book book) {

        try {

            Book updatedBook = bookService.updateBook(id, book);

            if (updatedBook != null) {

                return ResponseEntity.ok(updatedBook);
            }

            return ResponseEntity.notFound().build();

        } catch (Exception e) {

            e.printStackTrace();

            return ResponseEntity.internalServerError().build();
        }
    }


    // =========================================================
    // 5. DELETE BOOK
    // DELETE http://localhost:8080/books/1
    // =========================================================

    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteBook(@PathVariable int id) {

        try {

            Book deletedBook = bookService.deleteBook(id);

            if (deletedBook != null) {

                return ResponseEntity.ok("Book deleted successfully");
            }

            return ResponseEntity.notFound().build();

        } catch (Exception e) {

            e.printStackTrace();

            return ResponseEntity.internalServerError().build();
        }
    }
}