package com.digidinos.shopping.dao;

import java.util.List;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import com.digidinos.shopping.entity.Order;
import com.digidinos.shopping.model.OrderInfo;

@Repository
public class AdminOrderDAO {
	@Autowired
	private SessionFactory sessionFactory;

	public List<Order> getAllOrders() {
		Session session = sessionFactory.getCurrentSession();
		String sql = "SELECT DISTINCT o FROM Order o LEFT JOIN FETCH o.orderDetails";
		List<Order> list = session.createQuery(sql, Order.class).list();
		return list;
	}

	public OrderInfo getOrderInfo(Integer id) {
		Session session = sessionFactory.getCurrentSession();
		String sql = "SELECT DISTINCT o FROM Order o LEFT JOIN FETCH o.orderDetails Where o.id = :id";
		Order order = session.createQuery(sql, Order.class).setParameter("id", id).uniqueResult();

		session.close();
		if (order != null) {
			return new OrderInfo(order, order.getOrderDetails());
		}
		return null;
	}
}
