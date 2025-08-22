package com.digidinos.shopping.dao;

import java.util.List;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.query.Query;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import com.digidinos.shopping.entity.Order;

@Repository
public class OrderDAO {

    @Autowired
    private SessionFactory sessionFactory;

    private Session getCurrentSession() {
        return sessionFactory.getCurrentSession();
    }

    public void save(Order order) {
        getCurrentSession().save(order);
    }

    public int getMaxOrderNum() {
        String hql = "SELECT MAX(o.orderNum) FROM Order o";
        Number max = (Number) getCurrentSession().createQuery(hql).uniqueResult();
        return max != null ? max.intValue() : 0;
    }

    public Order getOrder(int id) {
        return getCurrentSession().get(Order.class, id);
    }
}