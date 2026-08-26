package com.lms.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.lms.dao.BookDao;
import com.lms.entity.Book;

@Service
@Transactional
public class BookService {

    @Autowired
    private BookDao bookDao;

    // 1. Save Book
    public void saveBook(Book book) {
        bookDao.saveBook(book);
    }

    // 2. Get All Books
    public List<Book> getAllBooks() {
        return bookDao.getAllBooks();
    }

    // 3. Get Book By ID
    public Book getBookById(int id) {
        return bookDao.getBookById(id);
    }

    // 4. Update Book
    public void updateBook(Book book) {
        bookDao.updateBook(book);
    }

    // 5. Delete Book
    public void deleteBook(int id) {
        bookDao.deleteBook(id);
    }
 // Search Books
    public List<Book> searchBooks(String keyword) {

        return bookDao.searchBooks(keyword);
    }
}