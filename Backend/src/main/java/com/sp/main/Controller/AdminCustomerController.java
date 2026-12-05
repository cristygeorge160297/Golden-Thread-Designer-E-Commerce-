package com.sp.main.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.sp.main.DTO.CustomerSignUpDto;
import com.sp.main.DTO.EmployeeDto;
import com.sp.main.Repository.CustomerRepo;

import jakarta.servlet.http.HttpSession;

@Controller
@RequestMapping("/admin")
public class AdminCustomerController {
	@Autowired
    private CustomerRepo customerRepo;
	
	@GetMapping("/customerPage")
	public String viewCustomers(HttpSession session, Model model) {

	    if (session.getAttribute("employeeId") == null) {
	        return "redirect:/employee/login";
	    }

	    model.addAttribute("CustomerSignUpDto", new CustomerSignUpDto());
	    model.addAttribute("customerList", customerRepo.getAllCustomer());

	    return "admin_customer";
	}
	
	@GetMapping("/customer/edit/{id}")
	public String editCustomer(@PathVariable int id,
	                           HttpSession session,Model model) {

	    if (session.getAttribute("employeeId") == null) {
	        return "redirect:/employee/login";
	    }

	    model.addAttribute("CustomerSignUpDto", customerRepo.getCustomerById(id));
	    model.addAttribute("customerList", customerRepo.getAllCustomer());

	    return "admin_customer";
	}
	
	@PostMapping("/customer/update")
	public String updateCustomer(
	        @ModelAttribute("CustomerSignUpDto") CustomerSignUpDto dto,
	        Model model,HttpSession session) {

	    if (session.getAttribute("employeeId") == null) {
	        return "redirect:/employee/login";
	    }
	    
	    String res = customerRepo.updateCustomer(dto);

	    model.addAttribute("msg", res);
	    model.addAttribute("CustomerSignUpDto", new CustomerSignUpDto());
	    model.addAttribute("customerList", customerRepo.getAllCustomer());

	    return "admin_customer";
	}
	
	@GetMapping("/customer/delete/{id}")
	public String deleteCustomer(@PathVariable int id,
	                             RedirectAttributes redirectAttributes,HttpSession session) {

	    if (session.getAttribute("employeeId") == null) {
	        return "redirect:/employee/login";
	    }

	    String res = customerRepo.deleteCustomer(id);
	    redirectAttributes.addFlashAttribute("msg", res);
	    return "redirect:/admin/customerPage";
	}
}

