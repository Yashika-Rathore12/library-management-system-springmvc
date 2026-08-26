package com.lms.controller;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.lms.entity.Book;
import com.lms.entity.BookCopy;
import com.lms.service.AuthorService;
import com.lms.service.BookCopyService;
import com.lms.service.BookService;
import com.lms.service.CategoryService;

@Controller
@RequestMapping("/book")
public class BookController {

    @Autowired
    private BookService bookService;

    @Autowired
    private BookCopyService bookCopyService;

    @Autowired
    private AuthorService authorService;

    @Autowired
    private CategoryService categoryService;


    // ==============================
    // 1. OPEN BOOK FORM
    // ==============================

    @GetMapping("/form")
    public String openBookForm(Model model) {

        model.addAttribute("book", new Book());

        model.addAttribute(
                "authors",
                authorService.getAllAuthors()
        );

        model.addAttribute(
                "categories",
                categoryService.getAllCategories()
        );

        return "book-form";
    }


    // ==============================
    // 2. SAVE BOOK
    // ==============================

    @PostMapping("/save")
    public String saveBook(
            @ModelAttribute Book book) {

        bookService.saveBook(book);

        return "redirect:/book/list";
    }


    // ==============================
    // 3. BOOK LIST
    // ==============================

    @GetMapping("/list")
    public String getAllBooks(Model model) {

        List<Book> books =
                bookService.getAllBooks();

        model.addAttribute(
                "books",
                books
        );

        List<BookCopy> availableCopies =
                bookCopyService.getAvailableBookCopies();

        Set<Integer> availableBookIds =
                new HashSet<>();

        for (BookCopy copy : availableCopies) {

            if (copy.getBook() != null) {

                availableBookIds.add(
                        copy.getBook().getBookId()
                );
            }
        }

        model.addAttribute(
                "availableBookIds",
                availableBookIds
        );

        return "book-list";
    }


    // ==============================
    // 4. EDIT BOOK
    // ==============================

    @GetMapping("/edit")
    public String editBook(
            @RequestParam("id") int id,
            Model model) {

        Book book =
                bookService.getBookById(id);

        model.addAttribute(
                "book",
                book
        );

        model.addAttribute(
                "authors",
                authorService.getAllAuthors()
        );

        model.addAttribute(
                "categories",
                categoryService.getAllCategories()
        );

        return "book-form";
    }


    // ==============================
    // 5. UPDATE BOOK
    // ==============================

    @PostMapping("/update")
    public String updateBook(
            @ModelAttribute Book book) {

        bookService.updateBook(book);

        return "redirect:/book/list";
    }


    // ==============================
    // 6. VIEW BOOK
    // ==============================

    @GetMapping("/view")
    public String getBookById(
            @RequestParam("id") int id,
            Model model) {

        Book book =
                bookService.getBookById(id);

        model.addAttribute(
                "book",
                book
        );

        return "book-details";
    }


    // ==============================
    // 7. DELETE BOOK
    // ==============================

    @GetMapping("/delete")
    public String deleteBook(
            @RequestParam("id") int id) {

        bookService.deleteBook(id);

        return "redirect:/book/list";
    }


    // ==============================
    // 8. OPEN SEARCH PAGE
    // ==============================

    @GetMapping("/search")
    public String searchPage(Model model) {

        model.addAttribute(
                "books",
                null
        );

        model.addAttribute(
                "availableBookIds",
                new HashSet<Integer>()
        );

        return "book-search";
    }


    // ==============================
    // 9. SEARCH BOOK
    // ==============================

    @GetMapping("/search/result")
    public String searchBooks(
            @RequestParam("keyword") String keyword,
            Model model) {

        List<Book> books =
                bookService.searchBooks(keyword);

        model.addAttribute(
                "books",
                books
        );

        model.addAttribute(
                "keyword",
                keyword
        );


        List<BookCopy> availableCopies =
                bookCopyService.getAvailableBookCopies();

        Set<Integer> availableBookIds =
                new HashSet<>();


        for (BookCopy copy : availableCopies) {

            if (copy.getBook() != null) {

                availableBookIds.add(
                        copy.getBook().getBookId()
                );
            }
        }


        model.addAttribute(
                "availableBookIds",
                availableBookIds
        );


        return "book-search";
    }
}