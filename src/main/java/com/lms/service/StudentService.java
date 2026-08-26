package com.lms.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.lms.dao.StudentDao;
import com.lms.entity.Student;

@Service
@Transactional
public class StudentService {

    @Autowired
    private StudentDao studentDao;

    // 1. Save Student
    public void saveStudent(Student student) {
        studentDao.saveStudent(student);
    }

    // 2. Get All Students
    public List<Student> getAllStudents() {
        return studentDao.getAllStudents();
    }

    // 3. Get Student By ID
    public Student getStudentById(int id) {
        return studentDao.getStudentById(id);
    }

    // 4. Update Student
    public void updateStudent(Student student) {
        studentDao.updateStudent(student);
    }

    // 5. Delete Student
    public void deleteStudent(int id) {
        studentDao.deleteStudent(id);
    }
 // 6. Student Login
    public Student loginStudent(String email, String password) {

        return studentDao.loginStudent(email, password);
    }
}