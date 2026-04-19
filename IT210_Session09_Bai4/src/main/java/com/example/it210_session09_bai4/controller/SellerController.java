package com.example.it210_session09_bai4.controller;


import com.example.it210_session09_bai4.model.Seller;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.bind.support.SessionStatus;

@Controller
@RequestMapping("/register")
@SessionAttributes("seller")
public class SellerController {

    @ModelAttribute("seller")
    public Seller createSeller() {
        return new Seller();
    }

    @GetMapping("/step1")
    public String step1(Model model) {
        return "step1";
    }

    @PostMapping("/step1")
    public String handleStep1(@ModelAttribute("seller") Seller seller) {
        return "redirect:/register/step2";
    }

    @GetMapping("/step2")
    public String step2() {
        return "step2";
    }

    @PostMapping("/step2")
    public String handleStep2(@ModelAttribute("seller") Seller seller) {
        return "redirect:/register/step3";
    }

    @GetMapping("/step3")
    public String step3(Model model) {
        return "step3";
    }

    @PostMapping("/complete")
    public String complete(
            @ModelAttribute("seller") Seller seller,
            SessionStatus status) {

        System.out.println("Saved: " + seller.getFullName());

        status.setComplete();

        return "success";
    }
}