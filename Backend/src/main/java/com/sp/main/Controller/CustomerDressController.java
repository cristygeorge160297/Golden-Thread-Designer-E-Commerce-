package com.sp.main.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;

import com.sp.main.Repository.DressRepo;

import jakarta.servlet.http.HttpSession;

@Controller
@RequestMapping("/customer")
public class CustomerDressController {
	@Autowired
    private DressRepo dressRepo;

    @GetMapping("/dress")
    public String viewDress(HttpSession session, Model model) {

        if (session.getAttribute("customerId") == null) {
            return "redirect:/login";
        }

        model.addAttribute("dressList", dressRepo.getAllDress());
        return "customer_dress";
    }  
    
    @GetMapping("/dress/view/{id}")
    public String viewDressDetails(@PathVariable int id,
                                   HttpSession session,Model model) {

        if (session.getAttribute("customerId") == null) {
            return "redirect:/login";
        }

        model.addAttribute("dress", dressRepo.getDressById(id));
        return "customer_dress_view";
    }
    
}
