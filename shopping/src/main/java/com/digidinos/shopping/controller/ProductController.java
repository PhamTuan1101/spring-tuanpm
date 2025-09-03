package com.digidinos.shopping.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;

import com.digidinos.shopping.dao.ProductDAO;
import com.digidinos.shopping.entity.Product;
import com.digidinos.shopping.model.ProductInfo;
import com.digidinos.shopping.service.ProductService;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;


@Controller
@RequestMapping("/products")
public class ProductController {

    @Autowired
    private ProductService productService;

    @GetMapping({"", "/"})
    public String showProductList(@RequestParam(defaultValue = "1") int page,
    							  @RequestParam(defaultValue = "8") int size,
    							  Model model) {
        List<ProductInfo> products = productService.getProductsPage(page, size);
        long totalProducts = productService.countProducts();
        int totalPages = (int) Math.ceil((double) totalProducts/size);
        model.addAttribute("products", products);
        model.addAttribute("currentPage", page);
        model.addAttribute("totalPages", totalPages);
        return "products/index";
    }
}

