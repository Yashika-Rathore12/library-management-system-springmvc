package com.lms.dao;

import java.util.List;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import com.lms.entity.Student;

@Repository
public class StudentDao {

    @Autowired
    private SessionFactory sessionFactory;

    // 1. Save Student
    public void saveStudent(Student student) {

        Session session = sessionFactory.getCurrentSession();

        session.persist(student);
    }

    // 2. Get All Students
    public List<Student> getAllStudents() {

        Session session = sessionFactory.getCurrentSession();

        return session.createQuery("from Student", Student.class).list();
    }

    // 3. Get Student By ID
    public Student getStudentById(int id) {

        Session session = sessionFactory.getCurrentSession();

        return session.get(Student.class, id);
    }

    // 4. Update Student
    public void updateStudent(Student student) {

        Session session = sessionFactory.getCurrentSession();

        session.merge(student);
    }

    // 5. Delete Student
    public void deleteStudent(int id) {

        Session session = sessionFactory.getCurrentSession();

        Student student = session.get(Student.class, id);

        if (student != null) {
            session.remove(student);
        }
    }
 // 6. Student Login
    public Student loginStudent(String email, String password) {

        Session session = sessionFactory.getCurrentSession();

        String hql = "from Student where email=:email and password=:password";

        return session.createQuery(hql, Student.class)
                .setParameter("email", email)
                .setParameter("password", password)
                .uniqueResult();
    }
}