package com.lms.dao;

import java.util.List;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import com.lms.entity.Category;

@Repository
public class CategoryDao {

    @Autowired
    private SessionFactory sessionFactory;


    // 1. Save Category
    public void saveCategory(Category category) {

        Session session = sessionFactory.getCurrentSession();

        session.persist(category);
    }


    // 2. Get All Categories
    public List<Category> getAllCategories() {

        Session session = sessionFactory.getCurrentSession();

        return session
                .createQuery("from Category", Category.class)
                .list();
    }


    // 3. Get Category By ID
    public Category getCategoryById(int id) {

        Session session = sessionFactory.getCurrentSession();

        return session.get(Category.class, id);
    }


    // 4. Update Category
    public void updateCategory(Category category) {

        Session session = sessionFactory.getCurrentSession();

        session.merge(category);
    }


    // 5. Delete Category
    public void deleteCategory(int id) {

        Session session = sessionFactory.getCurrentSession();

        Category category = session.get(Category.class, id);

        if (category != null) {
            session.remove(category);
        }
    }
}