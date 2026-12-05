package com.sp.main.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import com.sp.main.DTO.CustomRequestDto;
import com.sp.main.Repository.CustomRequestRepo;

import jakarta.servlet.http.HttpSession;
import jakarta.validation.Valid;

@Controller
@RequestMapping("/customer")
public class CustomerCustomRequestController {
	 @Autowired
	 private CustomRequestRepo customRequestRepo;
	 
		@GetMapping("/customRequest")
		public String openCustomRequest(HttpSession session, Model model) {

			Integer customerId = (Integer) session.getAttribute("customerId");

			if (customerId == null) {
				return "redirect:/login";
			}

			model.addAttribute("CustomRequestDto", new CustomRequestDto());
			model.addAttribute("requestList", customRequestRepo.getMyRequests(customerId));

			return "customer_custom_request";
		}
		
		@PostMapping("/customRequest/save")
		public String saveRequest(@Valid @ModelAttribute("CustomRequestDto") CustomRequestDto dto, 
				BindingResult result, HttpSession session, Model model) {

			Integer customerId = (Integer) session.getAttribute("customerId");

			if (customerId == null) {
				return "redirect:/login";
			}

			if (result.hasErrors()) {

				model.addAttribute("requestList", customRequestRepo.getMyRequests(customerId));
				return "customer_custom_request";
			}

			dto.setCus_id(customerId);

			String res = customRequestRepo.insertRequest(dto);

			model.addAttribute("msg", res);
			model.addAttribute("CustomRequestDto", new CustomRequestDto());
			model.addAttribute("requestList", customRequestRepo.getMyRequests(customerId));
			return "customer_custom_request";
		}
		
		@GetMapping("/myRequests")
		public String myRequests(HttpSession session, Model model) {

			Integer customerId = (Integer) session.getAttribute("customerId");

			if (customerId == null) {
				return "redirect:/login";
			}

			model.addAttribute("requestList", customRequestRepo.getMyRequests(customerId));

			 return "customer_custom_request";
		}
}
