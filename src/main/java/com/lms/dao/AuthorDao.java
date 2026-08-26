package com.lms.dao;

import java.util.List;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import com.lms.entity.Author;

@Repository
public class AuthorDao {

    @Autowired
    private SessionFactory sessionFactory;


    // 1. Save Author
    public void saveAuthor(Author author) {

        Session session = sessionFactory.getCurrentSession();

        session.persist(author);
    }


    // 2. Get All Authors
    public List<Author> getAllAuthors() {

        Session session = sessionFactory.getCurrentSession();

        return session
                .createQuery("from Author", Author.class)
                .list();
    }


    // 3. Get Author By ID
    public Author getAuthorById(int id) {

        Session session = sessionFactory.getCurrentSession();

        return session.get(Author.class, id);
    }


    // 4. Update Author
    public void updateAuthor(Author author) {

        Session session = sessionFactory.getCurrentSession();

        session.merge(author);
    }


    // 5. Delete Author
    public void deleteAuthor(int id) {

        Session session = sessionFactory.getCurrentSession();

        Author author = session.get(Author.class, id);

        if (author != null) {
            session.remove(author);
        }
    }
}