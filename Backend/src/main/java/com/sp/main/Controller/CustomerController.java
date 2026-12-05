package com.sp.main.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

import com.sp.main.DTO.CustomerLoginDto;
import com.sp.main.DTO.CustomerLoginResponseDto;
import com.sp.main.DTO.CustomerSignUpDto;
import com.sp.main.Repository.CustomerRepo;

import jakarta.servlet.http.HttpSession;
import jakarta.validation.Valid;
@Controller
public class CustomerController {
	@Autowired
	private CustomerRepo customerRepo;
	@Autowired
	private BCryptPasswordEncoder passwordEncoder;
	@GetMapping("/loginPage")
	public String openLoginPage(Model model) {
		model.addAttribute("CustomerLoginDto",new CustomerLoginDto());
		return "login";
	}
	
	@GetMapping("/registerPage")
	public String openRegisterPage(Model model) {
		model.addAttribute("CustomerSignUpDto",new CustomerSignUpDto());
		return "register";
	}
	
	@PostMapping("/registerForm") 
	 public String registerCustomer(
	      @Valid @ModelAttribute("CustomerSignUpDto") CustomerSignUpDto dto,
	       BindingResult result,Model model) {

	        // Validation errors
	        if (result.hasErrors()) {
	            return "register";
	        }

	        // Default role
	        dto.setCus_role("CUSTOMER");
	        //Bcrypt 
	        dto.setCus_password(passwordEncoder.encode(dto.getCus_password()));
	        // Call repository
	        String res = customerRepo.insertCustomer(dto);

	        // Send message to Thymeleaf
	        model.addAttribute("msg", res);

	        // Keep the form empty after successful registration
	        if ("SUCCESS".equalsIgnoreCase(res)) {
	            model.addAttribute("CustomerSignUpDto", new CustomerSignUpDto());
	        }
	        return "register";
	    }
	
	@PostMapping("/loginForm")
	public String loginCustomer( @Valid @ModelAttribute("CustomerLoginDto") CustomerLoginDto dto,
	        BindingResult result, Model model, HttpSession session) {
		
		// Validation
	    if (result.hasErrors()) {
	        return "login"; 
	    } 
	    CustomerLoginResponseDto response = customerRepo.login(dto);

	    if ("LOGIN SUCCESSFUL".equals(response.getRes())) {
	    	boolean match = passwordEncoder.matches( dto.getCus_password(), response.getCusPassword());
	        
	    	if(match) {
	    		if (!"ACTIVE".equalsIgnoreCase(response.getCusStatus())) {
		            model.addAttribute("msg", "Account is inactive");
		            return "login";
		        }
	       
	        session.setAttribute("customerId", response.getCusId());
	        session.setAttribute("customerName", response.getCusName());
	        session.setAttribute("customerRole", response.getCusRole());

	        return "redirect:/customer/dashboard";
	    		}
	    	}
	    model.addAttribute("msg", "Invalid Phone No");
	    return "login";
	    }

}	    
	 

