package com.lms.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.lms.entity.Author;
import com.lms.service.AuthorService;

@Controller
@RequestMapping("/author")
public class AuthorController {

    @Autowired
    private AuthorService authorService;


    // 1. Open Author Registration Form
    @GetMapping("/form")
    public String openAuthorForm(Model model) {

        model.addAttribute("author", new Author());

        return "author-form";
    }


    // 2. Save Author
    @PostMapping("/save")
    public String saveAuthor(@ModelAttribute Author author) {

        authorService.saveAuthor(author);

        return "redirect:/author/list";
    }


    // 3. Get All Authors
    @GetMapping("/list")
    public String getAllAuthors(Model model) {

        model.addAttribute(
                "authors",
                authorService.getAllAuthors()
        );

        return "author-list";
    }


    // 4. Open Update Form
    @GetMapping("/edit")
    public String editAuthor(
            @RequestParam("id") int id,
            Model model) {

        Author author = authorService.getAuthorById(id);

        model.addAttribute("author", author);

        return "author-form";
    }


    // 5. Update Author
    @PostMapping("/update")
    public String updateAuthor(
            @ModelAttribute Author author) {

        authorService.updateAuthor(author);

        return "redirect:/author/list";
    }


    // 6. Get Author By ID
    @GetMapping("/view")
    public String getAuthorById(
            @RequestParam("id") int id,
            Model model) {

        Author author = authorService.getAuthorById(id);

        model.addAttribute("author", author);

        return "author-details";
    }


    // 7. Delete Author
    @GetMapping("/delete")
    public String deleteAuthor(
            @RequestParam("id") int id) {

        authorService.deleteAuthor(id);

        return "redirect:/author/list";
    }
}