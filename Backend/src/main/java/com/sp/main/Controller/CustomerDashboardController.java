package com.sp.main.Controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import jakarta.servlet.http.HttpSession;
@Controller
@RequestMapping("/customer")
public class CustomerDashboardController {
	@GetMapping("/dashboard")
    public String openDashboard(HttpSession session, Model model) {

        // Check if customer is logged in
        if (session.getAttribute("customerName") == null) {
            return "redirect:/loginPage?unauthorized";
        }
        
        // Send session values to dashboard
        model.addAttribute("customerName", session.getAttribute("customerName"));
        model.addAttribute("customerRole", session.getAttribute("customerRole"));

        return "customer_dashboard"; 
    }

	  @GetMapping("/logout")
	    public String logout(HttpSession session) {

	        session.invalidate(); // Clears all session data

	        return "redirect:/loginPage";
	    } 
}
