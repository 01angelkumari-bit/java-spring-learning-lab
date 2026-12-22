package com.sb_api_test.controller;

import com.sb_api_test.entities.Author;
import com.sb_api_test.service.AuthorService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/authors")
public class AuthorController {

    private AuthorService authorService;

    public AuthorController(AuthorService authorService) {
        this.authorService = authorService;
    }


    // =========================================================
    // 1. GET ALL AUTHORS
    // GET http://localhost:8080/authors
    // =========================================================

    @GetMapping
    public ResponseEntity<List<Author>> getAllAuthors() {

        try {

            List<Author> authors = authorService.getAllAuthors();

            if (authors != null) {
                return ResponseEntity.ok(authors);
            }

            return ResponseEntity.internalServerError().build();

        } catch (Exception e) {

            e.printStackTrace();

            return ResponseEntity.internalServerError().build();
        }
    }


    // =========================================================
    // 2. GET AUTHOR BY ID
    // GET http://localhost:8080/authors/1
    // =========================================================

    @GetMapping("/{id}")
    public ResponseEntity<Author> getAuthor(@PathVariable int id) {

        try {

            Author author = authorService.getAuthor(id);

            if (author != null) {
                return ResponseEntity.ok(author);
            }

            return ResponseEntity.notFound().build();

        } catch (Exception e) {

            e.printStackTrace();

            return ResponseEntity.internalServerError().build();
        }
    }


    // =========================================================
    // 3. ADD AUTHOR
    // POST http://localhost:8080/authors
    // =========================================================

    @PostMapping
    public ResponseEntity<Author> addAuthor(
            @RequestBody Author author) {

        try {

            Author savedAuthor = authorService.addAuthor(author);

            if (savedAuthor != null) {

                return ResponseEntity
                        .status(201)
                        .body(savedAuthor);
            }

            return ResponseEntity.internalServerError().build();

        } catch (Exception e) {

            e.printStackTrace();

            return ResponseEntity.internalServerError().build();
        }
    }


    // =========================================================
    // 4. UPDATE AUTHOR
    // PUT http://localhost:8080/authors/1
    // =========================================================

    @PutMapping("/{id}")
    public ResponseEntity<Author> updateAuthor(
            @PathVariable int id,
            @RequestBody Author author) {

        try {

            Author updatedAuthor =
                    authorService.updateAuthor(id, author);

            if (updatedAuthor != null) {

                return ResponseEntity.ok(updatedAuthor);
            }

            return ResponseEntity.notFound().build();

        } catch (Exception e) {

            e.printStackTrace();

            return ResponseEntity.internalServerError().build();
        }
    }


    // =========================================================
    // 5. DELETE AUTHOR
    // DELETE http://localhost:8080/authors/1
    // =========================================================

    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteAuthor(
            @PathVariable int id) {

        try {

            Author deletedAuthor =
                    authorService.deleteAuthor(id);

            if (deletedAuthor != null) {

                return ResponseEntity.ok(
                        "Author deleted successfully"
                );
            }

            return ResponseEntity.notFound().build();

        } catch (Exception e) {

            e.printStackTrace();

            return ResponseEntity.internalServerError().build();
        }
    }
}