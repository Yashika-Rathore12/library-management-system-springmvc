package com.lms.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.lms.dao.BookCopyDao;
import com.lms.entity.BookCopy;

@Service
@Transactional
public class BookCopyService {

    @Autowired
    private BookCopyDao bookCopyDao;

    // ==============================
    // GET ALL
    // ==============================

    public List<BookCopy> getAllBookCopies() {

        return bookCopyDao.getAllBookCopies();
    }

    // ==============================
    // GET BY ID
    // ==============================

    public BookCopy getBookCopyById(int id) {

        return bookCopyDao.getBookCopyById(id);
    }

    // ==============================
    // GET BY BOOK ID
    // ==============================

    public List<BookCopy> getBookCopiesByBookId(int bookId) {

        return bookCopyDao.getBookCopiesByBookId(bookId);
    }

    // ==============================
    // GET AVAILABLE COPIES
    // ==============================

    public List<BookCopy> getAvailableBookCopies() {

        return bookCopyDao.getAvailableBookCopies();
    }

    // ==============================
    // GET ONE AVAILABLE COPY
    // ==============================

    public BookCopy getAvailableBookCopyByBookId(int bookId) {

        return bookCopyDao.getAvailableBookCopyByBookId(bookId);
    }

    // ==============================
    // UPDATE
    // ==============================

    public void updateBookCopy(BookCopy bookCopy) {

        bookCopyDao.updateBookCopy(bookCopy);
    }

    // ==============================
    // SAVE
    // ==============================

    public void saveBookCopy(BookCopy bookCopy) {

        bookCopyDao.saveBookCopy(bookCopy);
    }

    // ==============================
    // DELETE
    // ==============================

    public void deleteBookCopy(int id) {

        bookCopyDao.deleteBookCopy(id);
    }
}