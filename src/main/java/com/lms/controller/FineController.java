package com.lms.controller;

import java.time.LocalDate;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.lms.dao.IssueDao;
import com.lms.entity.Issue;

import jakarta.transaction.Transactional;

@Controller
@RequestMapping("/fine")
public class FineController {

    @Autowired
    private IssueDao issueDao;

    // Mark Fine as Paid
    @PostMapping("/pay")
    @Transactional
    public String payFine(@RequestParam("issueId") int issueId) {

        Issue issue = issueDao.getIssueById(issueId);

        if (issue != null) {

            issue.setFinePaid(true);

            issue.setFinePaymentDate(LocalDate.now());

            issueDao.updateIssue(issue);
        }

        return "redirect:/issue/list";
    }
}