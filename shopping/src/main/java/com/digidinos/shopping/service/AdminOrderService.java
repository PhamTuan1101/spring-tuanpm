package com.digidinos.shopping.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.digidinos.shopping.dao.AdminOrderDAO;
import com.digidinos.shopping.entity.Order;
import com.digidinos.shopping.model.OrderInfo;

@Service
@Transactional
public class AdminOrderService {
	@Autowired
	private AdminOrderDAO adminOrderDAO;
	
	public List<Order> getAllOrders(){
		return adminOrderDAO.getAllOrders();
	}
	
	public OrderInfo getOrderInfo(Integer id) {
        return adminOrderDAO.getOrderInfo(id);
    }
}
