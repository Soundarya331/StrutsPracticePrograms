package com.training.dao;

import org.hibernate.Session;
import org.springframework.stereotype.Repository;

import com.training.entity.User;
import com.training.util.HibernateUtil;
@Repository
public class UserDAO {

    public User validateUser(String username, String password) {

        Session session = HibernateUtil.getSessionFactory().openSession();

        User user = session.createQuery(
                "FROM User WHERE username = :u AND password = :p",
                User.class)
                .setParameter("u", username)
                .setParameter("p", password)
                .uniqueResult();

        session.close();
        return user;
    }
}
