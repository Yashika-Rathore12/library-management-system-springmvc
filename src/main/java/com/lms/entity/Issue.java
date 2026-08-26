package com.lms.entity;

import java.time.LocalDate;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;

@Entity
public class Issue {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int issueId;

    private LocalDate issueDate;

    private LocalDate dueDate;

    private LocalDate returnDate;

    private String status;

    // Fine amount
    private double fine;

    // Fine payment details
    private boolean finePaid;

    private LocalDate finePaymentDate;

    @ManyToOne
    @JoinColumn(name = "student_id")
    private Student student;

    @ManyToOne
    @JoinColumn(name = "book_copy_id")
    private BookCopy bookCopy;


    // =============================
    // DEFAULT CONSTRUCTOR
    // =============================

    public Issue() {
        super();
    }


    // =============================
    // CONSTRUCTOR
    // =============================

    public Issue(LocalDate issueDate,
                 LocalDate dueDate,
                 LocalDate returnDate,
                 String status,
                 Student student,
                 BookCopy bookCopy) {

        super();

        this.issueDate = issueDate;
        this.dueDate = dueDate;
        this.returnDate = returnDate;
        this.status = status;
        this.student = student;
        this.bookCopy = bookCopy;
    }


    // =============================
    // GETTERS AND SETTERS
    // =============================

    public int getIssueId() {
        return issueId;
    }

    public void setIssueId(int issueId) {
        this.issueId = issueId;
    }


    public LocalDate getIssueDate() {
        return issueDate;
    }

    public void setIssueDate(LocalDate issueDate) {
        this.issueDate = issueDate;
    }


    public LocalDate getDueDate() {
        return dueDate;
    }

    public void setDueDate(LocalDate dueDate) {
        this.dueDate = dueDate;
    }


    public LocalDate getReturnDate() {
        return returnDate;
    }

    public void setReturnDate(LocalDate returnDate) {
        this.returnDate = returnDate;
    }


    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }


    public double getFine() {
        return fine;
    }

    public void setFine(double fine) {
        this.fine = fine;
    }


    // =============================
    // FINE PAYMENT
    // =============================

    public boolean isFinePaid() {
        return finePaid;
    }

    public void setFinePaid(boolean finePaid) {
        this.finePaid = finePaid;
    }


    public LocalDate getFinePaymentDate() {
        return finePaymentDate;
    }

    public void setFinePaymentDate(LocalDate finePaymentDate) {
        this.finePaymentDate = finePaymentDate;
    }


    // =============================
    // STUDENT
    // =============================

    public Student getStudent() {
        return student;
    }

    public void setStudent(Student student) {
        this.student = student;
    }


    // =============================
    // BOOK COPY
    // =============================

    public BookCopy getBookCopy() {
        return bookCopy;
    }

    public void setBookCopy(BookCopy bookCopy) {
        this.bookCopy = bookCopy;
    }


    // =============================
    // TO STRING
    // =============================

    @Override
    public String toString() {

        return "Issue [issueId=" + issueId
                + ", issueDate=" + issueDate
                + ", dueDate=" + dueDate
                + ", returnDate=" + returnDate
                + ", status=" + status
                + ", fine=" + fine
                + ", finePaid=" + finePaid
                + ", finePaymentDate=" + finePaymentDate
                + "]";
    }
}