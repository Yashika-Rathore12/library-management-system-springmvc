package com.lms.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.lms.dao.AdminDao;
import com.lms.entity.Admin;

@Service
@Transactional
public class AdminService {

    @Autowired
    private AdminDao adminDao;

    // Method 1 : Save Admin
    public void saveAdmin(Admin admin) {

        adminDao.saveAdmin(admin);
    }

    // Method 2 : Login Admin
    public Admin loginAdmin(String email, String password) {

        return adminDao.loginAdmin(email, password);
    }
}