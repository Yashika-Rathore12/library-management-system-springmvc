package com.lms.dao;

import java.util.List;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import com.lms.entity.BookCopy;

@Repository
public class BookCopyDao {

    @Autowired
    private SessionFactory sessionFactory;

    // ==============================
    // SAVE BOOK COPY
    // ==============================

    public void saveBookCopy(BookCopy bookCopy) {

        Session session = sessionFactory.getCurrentSession();

        session.persist(bookCopy);
    }

    // ==============================
    // GET ALL BOOK COPIES
    // ==============================

    public List<BookCopy> getAllBookCopies() {

        Session session = sessionFactory.getCurrentSession();

        return session.createQuery(
                "from BookCopy",
                BookCopy.class
        ).getResultList();
    }

    // ==============================
    // GET BOOK COPY BY ID
    // ==============================

    public BookCopy getBookCopyById(int id) {

        Session session = sessionFactory.getCurrentSession();

        return session.get(BookCopy.class, id);
    }

    // ==============================
    // GET COPIES BY BOOK ID
    // ==============================

    public List<BookCopy> getBookCopiesByBookId(int bookId) {

        Session session = sessionFactory.getCurrentSession();

        return session.createQuery(
                "from BookCopy bc where bc.book.bookId = :bookId",
                BookCopy.class
        )
        .setParameter("bookId", bookId)
        .getResultList();
    }

    // ==============================
    // GET AVAILABLE COPIES
    // ==============================

    public List<BookCopy> getAvailableBookCopies() {

        Session session = sessionFactory.getCurrentSession();

        return session.createQuery(
                "from BookCopy bc where upper(bc.status) = 'AVAILABLE'",
                BookCopy.class
        ).getResultList();
    }

    // ==============================
    // GET ONE AVAILABLE COPY
    // ==============================

    public BookCopy getAvailableBookCopyByBookId(int bookId) {

        Session session = sessionFactory.getCurrentSession();

        List<BookCopy> copies = session.createQuery(
                "from BookCopy bc " +
                "where bc.book.bookId = :bookId " +
                "and upper(bc.status) = 'AVAILABLE'",
                BookCopy.class
        )
        .setParameter("bookId", bookId)
        .setMaxResults(1)
        .getResultList();

        if (copies.isEmpty()) {
            return null;
        }

        return copies.get(0);
    }

    // ==============================
    // UPDATE BOOK COPY
    // ==============================

    public void updateBookCopy(BookCopy bookCopy) {

        Session session = sessionFactory.getCurrentSession();

        session.merge(bookCopy);
    }

    // ==============================
    // DELETE BOOK COPY
    // ==============================

    public void deleteBookCopy(int id) {

        Session session = sessionFactory.getCurrentSession();

        BookCopy bookCopy = session.get(BookCopy.class, id);

        if (bookCopy != null) {
            session.remove(bookCopy);
        }
    }
}