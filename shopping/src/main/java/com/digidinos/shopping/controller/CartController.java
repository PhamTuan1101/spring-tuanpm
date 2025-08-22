package com.digidinos.shopping.controller;

import java.util.Collection;

import javax.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import com.digidinos.shopping.entity.Product;
import com.digidinos.shopping.model.CartItem;
import com.digidinos.shopping.model.ProductInfo;
import com.digidinos.shopping.service.CartService;
import com.digidinos.shopping.service.ProductService;

@Controller
@RequestMapping("/cart")
public class CartController {

    @Autowired
    private CartService cartService;

    @Autowired
    private ProductService productService;

    @GetMapping({"", "/"})
    public String viewCart(HttpSession session, Model model) {
        Collection<CartItem> items = cartService.getCartItems(session);
        double total = cartService.getTotalAmount(session);
        model.addAttribute("items", items);
        model.addAttribute("total", total);
        return "cart/index";
    }

    @PostMapping("/add")
    public String addToCart(@RequestParam("productId") int productId,
                            @RequestParam(defaultValue = "1") int quantity,
                            HttpSession session) {
        ProductInfo productInfo = productService.getProductInfoById(productId);
        if (productInfo != null) {
            cartService.addToCart(session, productInfo, quantity);
        } else {
            System.out.println("Product not found with id: " + productId);
        }
        return "redirect:/cart";
    }

    @GetMapping("/remove/{id}")
    public String removeFromCart(@PathVariable("id") int id, HttpSession session) {
        cartService.removeFromCart(session, id);
        return "redirect:/cart";
    }
}
