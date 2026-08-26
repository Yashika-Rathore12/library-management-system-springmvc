package com.lms.service;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.lms.dao.IssueDao;
import com.lms.entity.BookCopy;
import com.lms.entity.Issue;
import com.lms.entity.Student;

@Service
@Transactional
public class IssueService {

    @Autowired
    private IssueDao issueDao;

    @Autowired
    private BookCopyService bookCopyService;

    @Autowired
    private StudentService studentService;

    // ==============================
    // ADMIN SAVE ISSUE
    // ==============================

    public void saveIssue(Issue issue) {

        issue.setIssueDate(
                issue.getIssueDate() != null
                        ? issue.getIssueDate()
                        : LocalDate.now()
        );

        if (issue.getStatus() == null ||
                issue.getStatus().isEmpty()) {

            issue.setStatus("ISSUED");
        }

        issue.setFine(0);
        issue.setFinePaid(false);
        issue.setFinePaymentDate(null);

        // Book copy ko ISSUED karo
        if (issue.getBookCopy() != null) {

            issue.getBookCopy().setStatus("ISSUED");

            bookCopyService.updateBookCopy(
                    issue.getBookCopy()
            );
        }

        issueDao.saveIssue(issue);
    }

    // ==============================
    // STUDENT ISSUE BOOK
    // ==============================

    public boolean issueBookForStudent(
            int studentId,
            int bookId) {

        // 1. Available copy find karo
        BookCopy availableCopy =
                bookCopyService.getAvailableBookCopyByBookId(bookId);

        // Copy available nahi hai
        if (availableCopy == null) {
            return false;
        }

        // 2. Student find karo
        Student student =
                studentService.getStudentById(studentId);

        if (student == null) {
            return false;
        }

        // 3. New Issue create karo
        Issue issue = new Issue();

        issue.setIssueDate(LocalDate.now());

        // Example: 14 days due date
        issue.setDueDate(
                LocalDate.now().plusDays(14)
        );

        issue.setReturnDate(null);

        issue.setStatus("ISSUED");

        issue.setFine(0);

        issue.setFinePaid(false);

        issue.setFinePaymentDate(null);

        issue.setStudent(student);

        issue.setBookCopy(availableCopy);

        // 4. Copy ko ISSUED karo
        availableCopy.setStatus("ISSUED");

        bookCopyService.updateBookCopy(
                availableCopy
        );

        // 5. Issue save karo
        issueDao.saveIssue(issue);

        return true;
    }

    // ==============================
    // GET ALL ISSUES
    // ==============================

    public List<Issue> getAllIssues() {

        return issueDao.getAllIssues();
    }

    // ==============================
    // GET ISSUE BY ID
    // ==============================

    public Issue getIssueById(int id) {

        return issueDao.getIssueById(id);
    }

    // ==============================
    // GET STUDENT ISSUES
    // ==============================

    public List<Issue> getIssuesByStudent(int studentId) {

        return issueDao.getIssuesByStudent(studentId);
    }

    // ==============================
    // UPDATE ISSUE
    // ==============================

    public void updateIssue(Issue issue) {

        Issue existingIssue =
                issueDao.getIssueById(
                        issue.getIssueId()
                );

        if (existingIssue != null) {

            existingIssue.setIssueDate(
                    issue.getIssueDate()
            );

            existingIssue.setDueDate(
                    issue.getDueDate()
            );

            existingIssue.setReturnDate(
                    issue.getReturnDate()
            );

            existingIssue.setStatus(
                    issue.getStatus()
            );

            existingIssue.setStudent(
                    issue.getStudent()
            );

            existingIssue.setBookCopy(
                    issue.getBookCopy()
            );

            existingIssue.setFine(
                    issue.getFine()
            );

            issueDao.updateIssue(existingIssue);
        }
    }

    // ==============================
    // DELETE ISSUE
    // ==============================

    public void deleteIssue(int id) {

        issueDao.deleteIssue(id);
    }

    // ==============================
    // RETURN BOOK
    // ==============================

    public void returnBook(int id) {

        Issue issue =
                issueDao.getIssueById(id);

        if (issue != null) {

            LocalDate returnDate =
                    LocalDate.now();

            issue.setReturnDate(returnDate);

            issue.setStatus("RETURNED");

            // =========================
            // CALCULATE FINE
            // ₹10 PER LATE DAY
            // =========================

            double fine = 0;

            if (issue.getDueDate() != null &&
                    returnDate.isAfter(
                            issue.getDueDate()
                    )) {

                long lateDays =
                        ChronoUnit.DAYS.between(
                                issue.getDueDate(),
                                returnDate
                        );

                fine = lateDays * 10;
            }

            issue.setFine(fine);

            if (fine > 0) {

                issue.setFinePaid(false);

                issue.setFinePaymentDate(null);

            } else {

                issue.setFinePaid(true);

                issue.setFinePaymentDate(null);
            }

            // =========================
            // BOOK COPY AVAILABLE
            // =========================

            if (issue.getBookCopy() != null) {

                issue.getBookCopy()
                     .setStatus("AVAILABLE");

                bookCopyService.updateBookCopy(
                        issue.getBookCopy()
                );
            }

            issueDao.updateIssue(issue);
        }
    }

    // ==============================
    // TOTAL FINE FOR STUDENT
    // ==============================

    public double getFineForStudent(
            int studentId) {

        List<Issue> issues =
                issueDao.getIssuesByStudent(
                        studentId
                );

        double totalFine = 0;

        for (Issue issue : issues) {

            totalFine += issue.getFine();
        }

        return totalFine;
    }
}