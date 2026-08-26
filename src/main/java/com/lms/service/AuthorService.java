package com.lms.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.lms.dao.AuthorDao;
import com.lms.entity.Author;

@Service
@Transactional
public class AuthorService {

    @Autowired
    private AuthorDao authorDao;


    // 1. Save Author
    public void saveAuthor(Author author) {

        authorDao.saveAuthor(author);
    }


    // 2. Get All Authors
    public List<Author> getAllAuthors() {

        return authorDao.getAllAuthors();
    }


    // 3. Get Author By ID
    public Author getAuthorById(int id) {

        return authorDao.getAuthorById(id);
    }


    // 4. Update Author
    public void updateAuthor(Author author) {

        authorDao.updateAuthor(author);
    }


    // 5. Delete Author
    public void deleteAuthor(int id) {

        authorDao.deleteAuthor(id);
    }
}