package com.digidinos.shopping.service;

import java.util.Date;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.digidinos.shopping.dao.OrderDAO;
import com.digidinos.shopping.entity.Order;
import com.digidinos.shopping.entity.OrderDetail;
import com.digidinos.shopping.entity.Product;
import com.digidinos.shopping.model.CartItem;
import com.digidinos.shopping.model.ProductInfo;

@Service
public class OrderService {

    @Autowired
    private OrderDAO orderDAO;
    @Autowired
    private ProductService productService;

    @Transactional
    public Order placeOrder(String customerName, String email, String phone, String address,
                            Iterable<CartItem> cartItems) {

        int orderNum = orderDAO.getMaxOrderNum() + 1;

        Order order = new Order();
        order.setOrderNum(orderNum);
        order.setOrderDate(new Date());
        order.setCustomerName(customerName);
        order.setCustomerEmail(email);
        order.setCustomerPhone(phone);
        order.setCustomerAddress(address);

        double total = 0;
        for (CartItem item : cartItems) {
        	ProductInfo productInfo = item.getProductInfo();
            Product product = productService.getProductById(productInfo.getId());
            OrderDetail detail = new OrderDetail();
            detail.setOrder(order);
            detail.setProduct(product);
            detail.setQuantity(item.getQuantity());
            detail.setPrice(product.getPrice());
            detail.setAmount(product.getPrice() * item.getQuantity());

            order.getOrderDetails().add(detail);
            total += product.getPrice() * item.getQuantity();
        }

        order.setAmount(total);

        orderDAO.save(order);

        return order;
    }
}