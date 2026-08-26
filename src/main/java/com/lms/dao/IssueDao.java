package com.lms.dao;

import java.util.List;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import com.lms.entity.Issue;

@Repository
public class IssueDao {

    @Autowired
    private SessionFactory sessionFactory;

    // ==============================
    // SAVE ISSUE
    // ==============================

    public void saveIssue(Issue issue) {

        Session session = sessionFactory.getCurrentSession();

        session.persist(issue);
    }

    // ==============================
    // GET ALL ISSUES
    // ==============================

    public List<Issue> getAllIssues() {

        Session session = sessionFactory.getCurrentSession();

        return session.createQuery(
                "from Issue",
                Issue.class
        ).getResultList();
    }

    // ==============================
    // GET ISSUE BY ID
    // ==============================

    public Issue getIssueById(int id) {

        Session session = sessionFactory.getCurrentSession();

        return session.get(Issue.class, id);
    }

    // ==============================
    // GET ISSUES BY STUDENT
    // ==============================

    public List<Issue> getIssuesByStudent(int studentId) {

        Session session = sessionFactory.getCurrentSession();

        return session.createQuery(
                "from Issue i " +
                "where i.student.studentId = :studentId " +
                "order by i.issueDate desc",
                Issue.class
        )
        .setParameter("studentId", studentId)
        .getResultList();
    }

    // ==============================
    // UPDATE
    // ==============================

    public void updateIssue(Issue issue) {

        Session session = sessionFactory.getCurrentSession();

        session.merge(issue);
    }

    // ==============================
    // DELETE
    // ==============================

    public void deleteIssue(int id) {

        Session session = sessionFactory.getCurrentSession();

        Issue issue = session.get(Issue.class, id);

        if (issue != null) {
            session.remove(issue);
        }
    }
}