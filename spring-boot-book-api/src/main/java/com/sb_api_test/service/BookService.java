package com.sb_api_test.service;

import com.sb_api_test.entities.Book;
import com.sb_api_test.repository.BookRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class BookService {

    private BookRepository bookRepository;

    public BookService(BookRepository bookRepository) {
        this.bookRepository = bookRepository;
    }

    // GET ALL
    public List<Book> getAllBooks() {

        try {
            return bookRepository.findAll();

        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    // GET BY ID
    public Book getBook(int id) {

        try {
            return bookRepository.findById(id).orElse(null);

        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    // POST
    public Book addBook(Book book) {

        try {
            return bookRepository.save(book);

        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    // PUT
    public Book updateBook(int id, Book updatedBook) {

        try {

            Book existingBook =
                    bookRepository.findById(id).orElse(null);

            if (existingBook != null) {

                existingBook.setTitle(updatedBook.getTitle());
                existingBook.setAuthor(updatedBook.getAuthor());
                existingBook.setPrice(updatedBook.getPrice());

                return bookRepository.save(existingBook);
            }

            return null;

        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    // DELETE
    public Book deleteBook(int id) {

        try {

            Book book =
                    bookRepository.findById(id).orElse(null);

            if (book != null) {
                bookRepository.deleteById(id);
            }

            return book;

        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }
}