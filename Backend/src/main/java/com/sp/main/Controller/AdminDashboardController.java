package com.sp.main.Controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import jakarta.servlet.http.HttpSession;

@Controller
	@RequestMapping("/admin")
	public class AdminDashboardController {

	    @GetMapping("/dashboard")
	    public String dashboard(HttpSession session, Model model) {

	        if (session.getAttribute("employeeId") == null) {
	            return "redirect:/employee/login";
	        }

	        model.addAttribute("employeeName",session.getAttribute("employeeName"));
	        model.addAttribute("employeeRole",session.getAttribute("employeeRole"));

	        return "admin_dashboard";
	    }
	    @GetMapping("/logout")
	    public String logout(HttpSession session) {

	        session.invalidate();

	        return "redirect:/employee/login";
	    }
	}

