package com.lms.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.lms.entity.Book;
import com.lms.entity.Reservation;
import com.lms.entity.Student;
import com.lms.service.BookService;
import com.lms.service.ReservationService;
import com.lms.service.StudentService;

import jakarta.servlet.http.HttpSession;

@Controller
@RequestMapping("/reservation")
public class ReservationController {

    @Autowired
    private ReservationService reservationService;

    @Autowired
    private BookService bookService;

    @Autowired
    private StudentService studentService;

    // =====================================================
    // STUDENT - OPEN RESERVATION FORM
    // =====================================================

    @GetMapping("/form")
    public String openReservationForm(
            @RequestParam("bookId") int bookId,
            Model model,
            HttpSession session) {

        Student student =
                (Student) session.getAttribute(
                        "loggedInStudent"
                );

        if (student == null) {

            return "redirect:/student/login";
        }

        Book book =
                bookService.getBookById(bookId);

        if (book == null) {

            return "redirect:/book/search";
        }

        Reservation reservation =
                new Reservation();

        reservation.setStudent(student);
        reservation.setBook(book);

        model.addAttribute(
                "reservation",
                reservation
        );

        model.addAttribute(
                "book",
                book
        );

        return "reservation-form";
    }

    // =====================================================
    // STUDENT - SAVE RESERVATION
    // =====================================================

    @PostMapping("/save")
    public String saveReservation(
            @RequestParam("bookId") int bookId,
            HttpSession session) {

        Student student =
                (Student) session.getAttribute(
                        "loggedInStudent"
                );

        if (student == null) {

            return "redirect:/student/login";
        }

        Book book =
                bookService.getBookById(bookId);

        if (book == null) {

            return "redirect:/book/search";
        }

        Reservation reservation =
                new Reservation();

        reservation.setStudent(student);
        reservation.setBook(book);

        reservationService.reserveBook(
                reservation
        );

        return "redirect:/student/reservations";
    }

    // =====================================================
    // STUDENT - CANCEL RESERVATION
    // =====================================================

    @GetMapping("/cancel")
    public String cancelReservation(
            @RequestParam("id") int id,
            HttpSession session) {

        Student student =
                (Student) session.getAttribute(
                        "loggedInStudent"
                );

        if (student == null) {

            return "redirect:/student/login";
        }

        reservationService.cancelReservation(id);

        return "redirect:/student/reservations";
    }

    // =====================================================
    // ADMIN - ALL RESERVATIONS
    // =====================================================

    @GetMapping("/list")
    public String getAllReservations(
            Model model) {

        model.addAttribute(
                "reservations",
                reservationService.getAllReservations()
        );

        return "reservation-list";
    }

    // =====================================================
    // ADMIN - EDIT RESERVATION
    // =====================================================

    @GetMapping("/edit")
    public String editReservation(
            @RequestParam("id") int id,
            Model model) {

        Reservation reservation =
                reservationService.getReservationById(id);

        if (reservation == null) {

            return "redirect:/reservation/list";
        }

        model.addAttribute(
                "reservation",
                reservation
        );

        model.addAttribute(
                "students",
                studentService.getAllStudents()
        );

        model.addAttribute(
                "books",
                bookService.getAllBooks()
        );

        return "reservation-form";
    }

    // =====================================================
    // ADMIN - UPDATE RESERVATION
    // =====================================================

    @PostMapping("/update")
    public String updateReservation(
            @RequestParam("reservationId") int reservationId,
            @RequestParam("studentId") int studentId,
            @RequestParam("bookId") int bookId,
            @RequestParam("status") String status) {

        Reservation reservation =
                reservationService.getReservationById(
                        reservationId
                );

        if (reservation != null) {

            reservation.setStudent(
                    studentService.getStudentById(
                            studentId
                    )
            );

            reservation.setBook(
                    bookService.getBookById(
                            bookId
                    )
            );

            reservation.setStatus(status);

            reservationService.updateReservation(
                    reservation
            );
        }

        return "redirect:/reservation/list";
    }

    // =====================================================
    // ADMIN - DELETE RESERVATION
    // =====================================================

    @GetMapping("/delete")
    public String deleteReservation(
            @RequestParam("id") int id) {

        reservationService.deleteReservation(id);

        return "redirect:/reservation/list";
    }
}