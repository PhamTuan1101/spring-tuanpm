package com.digidinos.shopping.model;

import java.util.Date;
import java.util.List;

import com.digidinos.shopping.entity.Order;
import com.digidinos.shopping.entity.OrderDetail;

public class OrderInfo {

	private Order order;

    private List<OrderDetail> details;
    
    public OrderInfo(Order order, List<OrderDetail> details) {
		super();
		this.order = order;
		this.details = details;
	}

	public OrderInfo() {

    }

	public Order getOrder() {
		return order;
	}

	public void setOrder(Order order) {
		this.order = order;
	}

	public List<OrderDetail> getDetails() {
		return details;
	}

	public void setDetails(List<OrderDetail> details) {
		this.details = details;
	}
    
    
}