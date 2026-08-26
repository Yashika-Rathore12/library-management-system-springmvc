package com.lms.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.lms.entity.Issue;
import com.lms.service.BookCopyService;
import com.lms.service.IssueService;
import com.lms.service.StudentService;

import jakarta.servlet.http.HttpSession;

@Controller
@RequestMapping("/issue")
public class IssueController {

    @Autowired
    private IssueService issueService;

    @Autowired
    private StudentService studentService;

    @Autowired
    private BookCopyService bookCopyService;

    // =========================================
    // ADMIN - OPEN ISSUE FORM
    // =========================================

    @GetMapping("/form")
    public String openIssueForm(Model model) {

        model.addAttribute(
                "issue",
                new Issue()
        );

        model.addAttribute(
                "students",
                studentService.getAllStudents()
        );

        model.addAttribute(
                "bookCopies",
                bookCopyService.getAvailableBookCopies()
        );

        return "issue-form";
    }

    // =========================================
    // ADMIN - SAVE ISSUE
    // =========================================

    @PostMapping("/save")
    public String saveIssue(
            @ModelAttribute Issue issue) {

        issueService.saveIssue(issue);

        return "redirect:/issue/list";
    }

    // =========================================
    // ADMIN - ALL ISSUES
    // =========================================

    @GetMapping("/list")
    public String getAllIssues(Model model) {

        model.addAttribute(
                "issues",
                issueService.getAllIssues()
        );

        return "issue-list";
    }

    // =========================================
    // ADMIN - EDIT
    // =========================================

    @GetMapping("/edit")
    public String editIssue(
            @RequestParam("id") int id,
            Model model) {

        Issue issue =
                issueService.getIssueById(id);

        model.addAttribute(
                "issue",
                issue
        );

        model.addAttribute(
                "students",
                studentService.getAllStudents()
        );

        model.addAttribute(
                "bookCopies",
                bookCopyService.getAvailableBookCopies()
        );

        return "issue-form";
    }

    // =========================================
    // ADMIN - UPDATE
    // =========================================

    @PostMapping("/update")
    public String updateIssue(
            @ModelAttribute Issue issue) {

        issueService.updateIssue(issue);

        return "redirect:/issue/list";
    }

    // =========================================
    // ADMIN - DELETE
    // =========================================

    @GetMapping("/delete")
    public String deleteIssue(
            @RequestParam("id") int id) {

        issueService.deleteIssue(id);

        return "redirect:/issue/list";
    }

    // =========================================
    // ADMIN - RETURN
    // =========================================

    @GetMapping("/return")
    public String returnBook(
            @RequestParam("id") int id) {

        issueService.returnBook(id);

        return "redirect:/issue/list";
    }

    // =========================================
    // STUDENT - ISSUE BOOK
    // =========================================

    @PostMapping("/student-issue")
    public String studentIssueBook(
            @RequestParam("bookId") int bookId,
            HttpSession session) {

        Integer studentId =
                (Integer) session.getAttribute(
                        "studentId"
                );

        // Student login nahi hai
        if (studentId == null) {

            return "redirect:/student/login";
        }

        boolean success =
                issueService.issueBookForStudent(
                        studentId,
                        bookId
                );

        if (success) {

            return "redirect:/student/issues";
        }

        // Copy available nahi hai
        return "redirect:/book/search";
    }
}