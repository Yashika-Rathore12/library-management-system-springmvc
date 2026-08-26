package com.lms.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.lms.entity.BookCopy;
import com.lms.service.BookCopyService;
import com.lms.service.BookService;

@Controller
@RequestMapping("/bookcopy")
public class BookCopyController {

    @Autowired
    private BookCopyService bookCopyService;

    @Autowired
    private BookService bookService;

    // 1. Open Add BookCopy Form
    @GetMapping("/form")
    public String openBookCopyForm(Model model) {

        model.addAttribute("bookCopy", new BookCopy());

        model.addAttribute("books", bookService.getAllBooks());

        return "bookcopy-form";
    }

    // 2. Save BookCopy
    @PostMapping("/save")
    public String saveBookCopy(@ModelAttribute BookCopy bookCopy) {

        bookCopyService.saveBookCopy(bookCopy);

        return "redirect:/bookcopy/list";
    }

    // 3. Get All BookCopies
    @GetMapping("/list")
    public String getAllBookCopies(Model model) {

        model.addAttribute(
                "bookCopies",
                bookCopyService.getAllBookCopies()
        );

        return "bookcopy-list";
    }

    // 4. Open Update Form
    @GetMapping("/edit")
    public String editBookCopy(@RequestParam("id") int id,
                               Model model) {

        BookCopy bookCopy = bookCopyService.getBookCopyById(id);

        model.addAttribute("bookCopy", bookCopy);

        model.addAttribute("books", bookService.getAllBooks());

        return "bookcopy-form";
    }

    // 5. Update BookCopy
    @PostMapping("/update")
    public String updateBookCopy(@ModelAttribute BookCopy bookCopy) {

        bookCopyService.updateBookCopy(bookCopy);

        return "redirect:/bookcopy/list";
    }

    // 6. Delete BookCopy
    @GetMapping("/delete")
    public String deleteBookCopy(@RequestParam("id") int id) {

        bookCopyService.deleteBookCopy(id);

        return "redirect:/bookcopy/list";
    }
}