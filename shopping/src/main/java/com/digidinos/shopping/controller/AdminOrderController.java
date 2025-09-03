package com.digidinos.shopping.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import com.digidinos.shopping.entity.Order;
import com.digidinos.shopping.service.AdminOrderService;

@Controller
@RequestMapping("/admin/order")
public class AdminOrderController {
	@Autowired
	private AdminOrderService adminOrderService;
	
	@GetMapping({"/", ""})
	public String GetAllOrder(Model model) {
		List<Order> list = adminOrderService.getAllOrders();
		model.addAttribute("orders", list);
		return "admin/order";
	}
}
