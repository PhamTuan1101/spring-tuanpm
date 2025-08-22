package com.digidinos.shopping.controller;

import com.digidinos.shopping.entity.Product;
import com.digidinos.shopping.service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;

@Controller
@RequestMapping("/admin/product")
public class AdminController {

    @Autowired
    private ProductService productService;

    @GetMapping({"","/"})
    public String showProductList(Model model) {
        List<Product> products = productService.getAllProducts();
        model.addAttribute("products", products);
        return "admin/product";
    }
    
    @GetMapping({"/form"})
    public String productForm(@RequestParam(value = "id", required = false) Integer id, Model model) {
    	Product product;
    	if (id != null) {
    		product = productService.getProductById(id);
    	}else {
    		product = new Product();
    	}
    	model.addAttribute("product", product);
    	return "admin/product-form";
    }
    
    @PostMapping("/save")
    public String saveProduct(@ModelAttribute("product") Product product) {
    	productService.saveProduct(product);
    	return "redirect:/admin/product";
    }
    

    @GetMapping("/delete/{id}")
    public String deleteProduct(@PathVariable("id") Integer id) {
        productService.deleteProduct(id);
        return "redirect:/admin/products";
    }
}