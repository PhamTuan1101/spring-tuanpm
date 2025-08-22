package com.digidinos.shopping.controller;


import java.util.Collection;

import javax.servlet.http.HttpSession;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import com.digidinos.shopping.service.CartService;
import com.digidinos.shopping.service.OrderService;
import com.digidinos.shopping.entity.Order;
import com.digidinos.shopping.model.CartItem;
@Controller

@RequestMapping("/order")
public class OrderController {

    @Autowired
    private CartService cartService;

    @Autowired
    private OrderService orderService;

    @GetMapping("/checkout")
    public String showCheckoutForm(HttpSession session, Model model) {
        model.addAttribute("cartItems", cartService.getCartItems(session));
        model.addAttribute("total", cartService.getTotalAmount(session));
        return "order/checkout";
    }

    @PostMapping("/checkout")
    public String processCheckout(@RequestParam String name,
                                  @RequestParam String email,
                                  @RequestParam String phone,
                                  @RequestParam String address,
                                  HttpSession session,
                                  Model model) {

        Collection<CartItem> cartItems = cartService.getCartItems(session);

        Order order = orderService.placeOrder(name, email, phone, address, cartItems);
        cartService.clearCart(session);

        model.addAttribute("order", order);
        return "order/success"; 
    }

    

}
