package com.lms.dao;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import com.lms.entity.Admin;

@Repository
public class AdminDao {

    @Autowired
    private SessionFactory sessionFactory;

    // Method 1 : Save Admin
    public void saveAdmin(Admin admin) {

        Session session = sessionFactory.getCurrentSession();
        session.persist(admin);
    }

    // Method 2 : Login Admin
    public Admin loginAdmin(String email, String password) {

        Session session = sessionFactory.getCurrentSession();

        String hql = "from Admin where email=:email and password=:password";

        return session.createQuery(hql, Admin.class)
                .setParameter("email", email)
                .setParameter("password", password)
                .uniqueResult();
    }
}