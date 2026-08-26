package com.lms.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.lms.entity.Book;
import com.lms.entity.Issue;
import com.lms.entity.Student;
import com.lms.service.BookCopyService;
import com.lms.service.BookService;
import com.lms.service.IssueService;
import com.lms.service.ReservationService;
import com.lms.service.StudentService;

import jakarta.servlet.http.HttpSession;

@Controller
@RequestMapping("/student")
public class StudentController {

    @Autowired
    private StudentService studentService;

    @Autowired
    private IssueService issueService;

    @Autowired
    private ReservationService reservationService;

    @Autowired
    private BookService bookService;

    @Autowired
    private BookCopyService bookCopyService;


    // =====================================================
    // STUDENT REGISTRATION
    // =====================================================

    @GetMapping("/form")
    public String openStudentForm(Model model) {

        model.addAttribute("student", new Student());

        return "student-form";
    }


    @PostMapping("/save")
    public String saveStudent(
            @ModelAttribute Student student) {

        studentService.saveStudent(student);

        return "redirect:/student/login";
    }


    // =====================================================
    // STUDENT LOGIN
    // =====================================================

    @GetMapping("/login")
    public String openStudentLogin() {

        return "student-login";
    }


    @PostMapping("/authenticate")
    public String authenticateStudent(
            @RequestParam("email") String email,
            @RequestParam("password") String password,
            Model model,
            HttpSession session) {

        Student student =
                studentService.loginStudent(email, password);

        if (student != null) {

            session.setAttribute(
                    "loggedInStudent",
                    student
            );

            session.setAttribute(
                    "studentId",
                    student.getStudentId()
            );

            return "redirect:/student/dashboard";
        }

        model.addAttribute(
                "error",
                "Invalid Email or Password"
        );

        return "student-login";
    }


    // =====================================================
    // STUDENT DASHBOARD
    // =====================================================

    @GetMapping("/dashboard")
    public String studentDashboard(
            HttpSession session,
            Model model) {

        Student student =
                (Student) session.getAttribute(
                        "loggedInStudent"
                );

        if (student == null) {

            return "redirect:/student/login";
        }

        model.addAttribute(
                "student",
                student
        );

        return "student-dashboard";
    }


    // =====================================================
    // AVAILABLE BOOKS
    // =====================================================

    @GetMapping("/available-books")
    public String availableBooks(
            HttpSession session,
            Model model) {

        Student student =
                (Student) session.getAttribute(
                        "loggedInStudent"
                );

        if (student == null) {

            return "redirect:/student/login";
        }

        model.addAttribute(
                "books",
                bookService.getAllBooks()
        );

        model.addAttribute(
                "bookCopies",
                bookCopyService.getAvailableBookCopies()
        );

        return "student-available-books";
    }


    // =====================================================
    // MY ISSUED BOOKS
    // =====================================================

    @GetMapping("/issues")
    public String myIssuedBooks(
            HttpSession session,
            Model model) {

        Student student =
                (Student) session.getAttribute(
                        "loggedInStudent"
                );

        if (student == null) {

            return "redirect:/student/login";
        }

        List<Issue> myIssues =
                issueService.getIssuesByStudent(
                        student.getStudentId()
                );

        model.addAttribute(
                "issues",
                myIssues
        );

        // IMPORTANT:
        // JSP file name = student-issued-books.jsp
        // So return name must be student-issued-books

        return "student-issued-books";
    }


    // =====================================================
    // MY RESERVATIONS
    // =====================================================

    @GetMapping("/reservations")
    public String myReservations(
            HttpSession session,
            Model model) {

        Student student =
                (Student) session.getAttribute(
                        "loggedInStudent"
                );

        if (student == null) {

            return "redirect:/student/login";
        }

        model.addAttribute(
                "reservations",
                reservationService.getReservationsByStudent(
                        student.getStudentId()
                )
        );

        return "student-reservations";
    }


    // =====================================================
    // MY FINE
    // =====================================================

    @GetMapping("/fine")
    public String myFine(
            HttpSession session,
            Model model) {

        Student student =
                (Student) session.getAttribute(
                        "loggedInStudent"
                );

        if (student == null) {

            return "redirect:/student/login";
        }

        List<Issue> myIssues =
                issueService.getIssuesByStudent(
                        student.getStudentId()
                );

        double totalFine = 0;

        for (Issue issue : myIssues) {

            totalFine += issue.getFine();
        }

        model.addAttribute(
                "fine",
                totalFine
        );

        return "student-fine";
    }


    // =====================================================
    // MY PROFILE
    // =====================================================

    @GetMapping("/profile")
    public String myProfile(
            HttpSession session,
            Model model) {

        Student student =
                (Student) session.getAttribute(
                        "loggedInStudent"
                );

        if (student == null) {

            return "redirect:/student/login";
        }

        model.addAttribute(
                "student",
                student
        );

        return "student-profile";
    }


    // =====================================================
    // EDIT PROFILE
    // =====================================================

    @GetMapping("/edit-profile")
    public String editProfile(
            HttpSession session,
            Model model) {

        Student student =
                (Student) session.getAttribute(
                        "loggedInStudent"
                );

        if (student == null) {

            return "redirect:/student/login";
        }

        model.addAttribute(
                "student",
                student
        );

        return "student-edit-profile";
    }


    @PostMapping("/update-profile")
    public String updateProfile(
            @ModelAttribute Student student,
            HttpSession session) {

        studentService.updateStudent(student);

        Student updatedStudent =
                studentService.getStudentById(
                        student.getStudentId()
                );

        session.setAttribute(
                "loggedInStudent",
                updatedStudent
        );

        session.setAttribute(
                "studentId",
                updatedStudent.getStudentId()
        );

        return "redirect:/student/profile";
    }


    // =====================================================
    // ADMIN - ALL STUDENTS
    // =====================================================

    @GetMapping("/list")
    public String getAllStudents(Model model) {

        model.addAttribute(
                "students",
                studentService.getAllStudents()
        );

        return "student-list";
    }


    // =====================================================
    // ADMIN - EDIT STUDENT
    // =====================================================

    @GetMapping("/edit")
    public String editStudent(
            @RequestParam("id") int id,
            Model model) {

        Student student =
                studentService.getStudentById(id);

        model.addAttribute(
                "student",
                student
        );

        return "student-form";
    }


    // =====================================================
    // ADMIN - UPDATE STUDENT
    // =====================================================

    @PostMapping("/update")
    public String updateStudent(
            @ModelAttribute Student student) {

        studentService.updateStudent(student);

        return "redirect:/student/list";
    }


    // =====================================================
    // ADMIN - VIEW STUDENT
    // =====================================================

    @GetMapping("/view")
    public String getStudentById(
            @RequestParam("id") int id,
            Model model) {

        Student student =
                studentService.getStudentById(id);

        model.addAttribute(
                "student",
                student
        );

        return "student-details";
    }


    // =====================================================
    // ADMIN - DELETE STUDENT
    // =====================================================

    @GetMapping("/delete")
    public String deleteStudent(
            @RequestParam("id") int id) {

        studentService.deleteStudent(id);

        return "redirect:/student/list";
    }


    // =====================================================
    // LOGOUT
    // =====================================================

    @GetMapping("/logout")
    public String logoutStudent(
            HttpSession session) {

        session.invalidate();

        return "redirect:/student/login";
    }
}