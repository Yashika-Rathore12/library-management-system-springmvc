package com.lms.config;

import java.util.Properties;

import javax.sql.DataSource;

import org.hibernate.SessionFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.jdbc.datasource.DriverManagerDataSource;
import org.springframework.orm.hibernate5.HibernateTransactionManager;
import org.springframework.orm.hibernate5.LocalSessionFactoryBean;
import org.springframework.transaction.annotation.EnableTransactionManagement;

@Configuration
@EnableTransactionManagement
@ComponentScan(basePackages = "com.lms")
public class HibernateConfig {

    // Database Connection
    @Bean
    public DataSource dataSource() {

        DriverManagerDataSource dataSource =
                new DriverManagerDataSource();

        dataSource.setDriverClassName(
                "com.mysql.cj.jdbc.Driver");

        dataSource.setUrl(
                "jdbc:mysql://localhost:3306/lms");

        dataSource.setUsername("root");

        dataSource.setPassword("root");

        return dataSource;
    }


    // Hibernate SessionFactory
    @Bean
    public LocalSessionFactoryBean sessionFactory(
            DataSource dataSource) {

        LocalSessionFactoryBean factory =
                new LocalSessionFactoryBean();

        factory.setDataSource(dataSource);

        factory.setPackagesToScan(
                "com.lms.entity");

        factory.setHibernateProperties(
                hibernateProperties());

        return factory;
    }


    // Hibernate Properties
    @Bean
    public Properties hibernateProperties() {

        Properties props = new Properties();

        props.put(
                "hibernate.dialect",
                "org.hibernate.dialect.MySQLDialect");

        props.put(
                "hibernate.hbm2ddl.auto",
                "update");

        props.put(
                "hibernate.show_sql",
                "true");

        props.put(
                "hibernate.format_sql",
                "true");

        return props;
    }


    // Transaction Manager
    @Bean
    public HibernateTransactionManager transactionManager(
            SessionFactory sessionFactory) {

        return new HibernateTransactionManager(
                sessionFactory);
    }
}