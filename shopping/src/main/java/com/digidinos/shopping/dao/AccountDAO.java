package com.digidinos.shopping.dao;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.query.Query;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Repository;

import com.digidinos.shopping.entity.Account;

@Repository
public class AccountDAO {
	 @Autowired
	    private SessionFactory sessionFactory;

	    public Account findByUser(String userName) {
	        Session session = sessionFactory.getCurrentSession();
	        String sql = "FROM Account WHERE userName = :userName AND isDelete = true";
	        Query<Account> query = session.createQuery(sql, Account.class);
	        query.setParameter("userName", userName);
	        return query.uniqueResult();
	    }
	   
}
