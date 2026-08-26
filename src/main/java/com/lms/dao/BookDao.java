package com.lms.dao;

import java.util.List;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import com.lms.entity.Book;

@Repository
public class BookDao {

    @Autowired
    private SessionFactory sessionFactory;

    // 1. Save Book
    public void saveBook(Book book) {

        Session session = sessionFactory.getCurrentSession();

        session.persist(book);
    }

    // 2. Get All Books
    public List<Book> getAllBooks() {

        Session session = sessionFactory.getCurrentSession();

        return session.createQuery("from Book", Book.class).list();
    }

    // 3. Get Book By ID
    public Book getBookById(int id) {

        Session session = sessionFactory.getCurrentSession();

        return session.get(Book.class, id);
    }

    // 4. Update Book
    public void updateBook(Book book) {

        Session session = sessionFactory.getCurrentSession();

        session.merge(book);
    }

    // 5. Delete Book
    public void deleteBook(int id) {

        Session session = sessionFactory.getCurrentSession();

        Book book = session.get(Book.class, id);

        if (book != null) {
            session.remove(book);
        }
    }
 // Search Book By Title
    public List<Book> searchBooks(String keyword) {

        Session session = sessionFactory.getCurrentSession();

        String hql = "from Book where lower(title) like :keyword";

        return session.createQuery(hql, Book.class)
                .setParameter("keyword", "%" + keyword.toLowerCase() + "%")
                .getResultList();
    }
}