package com.sb_api_test.service;

import com.sb_api_test.entities.Author;
import com.sb_api_test.repository.AuthorRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AuthorService {

    private AuthorRepository authorRepository;

    public AuthorService(AuthorRepository authorRepository) {
        this.authorRepository = authorRepository;
    }

    // GET ALL AUTHORS
    public List<Author> getAllAuthors() {

        try {

            return authorRepository.findAll();

        } catch (Exception e) {

            e.printStackTrace();
            return null;
        }
    }


    // GET AUTHOR BY ID
    public Author getAuthor(int id) {

        try {

            return authorRepository.findById(id).orElse(null);

        } catch (Exception e) {

            e.printStackTrace();
            return null;
        }
    }


    // ADD AUTHOR
    public Author addAuthor(Author author) {

        try {

            return authorRepository.save(author);

        } catch (Exception e) {

            e.printStackTrace();
            return null;
        }
    }


    // UPDATE AUTHOR
    public Author updateAuthor(int id, Author updatedAuthor) {

        try {

            Author existingAuthor =
                    authorRepository.findById(id).orElse(null);

            if (existingAuthor != null) {

                existingAuthor.setName(updatedAuthor.getName());
                existingAuthor.setEmail(updatedAuthor.getEmail());

                return authorRepository.save(existingAuthor);
            }

            return null;

        } catch (Exception e) {

            e.printStackTrace();
            return null;
        }
    }


    // DELETE AUTHOR
    public Author deleteAuthor(int id) {

        try {

            Author author =
                    authorRepository.findById(id).orElse(null);

            if (author != null) {

                authorRepository.deleteById(id);
            }

            return author;

        } catch (Exception e) {

            e.printStackTrace();
            return null;
        }
    }
}