package com.digidinos.shopping.controller;

import javax.servlet.http.HttpSession;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.digidinos.shopping.entity.Account;
import com.digidinos.shopping.service.AccountService;

@Controller
public class LoginController {

    @Autowired
    private AccountService accountService;

    @GetMapping("/login")
    public String loginForm() {
        return "login"; 
    }

    @PostMapping("/login")
    public String loginSubmit(@RequestParam String username,
                              @RequestParam String password,
                              HttpSession session,
                              Model model) {
    	System.out.println("hihi");
        System.out.println(username + password);
        Account account = accountService.login(username, password);
        if (account != null) {
            session.setAttribute("currentUser", account);
            return "redirect:/products"; 
        } else {
            model.addAttribute("error", "Sai username hoặc password");
            return "login";
        }
    }
}
