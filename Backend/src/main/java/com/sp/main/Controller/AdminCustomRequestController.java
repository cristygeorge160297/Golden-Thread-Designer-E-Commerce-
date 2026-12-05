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

import com.sp.main.DTO.CustomRequestDto;
import com.sp.main.Repository.CustomRequestRepo;

import jakarta.servlet.http.HttpSession;

@Controller
@RequestMapping("/admin")
public class AdminCustomRequestController {
	  @Autowired
	  private CustomRequestRepo customRequestRepo;
	  
		@GetMapping("/customRequests")
		public String viewRequests(HttpSession session, Model model) {

			if (session.getAttribute("employeeId") == null) {
				return "redirect:/employee/login";
			}
			model.addAttribute("CustomRequestDto", new CustomRequestDto());
			model.addAttribute("requestList", customRequestRepo.getAllRequests());

			return "emp_custom_request";
		}
		
		@GetMapping("/customRequest/edit/{id}")
		public String editRequest(@PathVariable int id,
		                          HttpSession session, Model model) {

		    if(session.getAttribute("employeeId")==null) {
		        return "redirect:/employee/login";
		    }

			model.addAttribute("CustomRequestDto", customRequestRepo.getRequestById(id));

			model.addAttribute("requestList", customRequestRepo.getAllRequests());

			return "emp_custom_request";
		}
		
		@PostMapping("/customRequest/update")
		public String updateRequest( @ModelAttribute("CustomRequestDto") CustomRequestDto dto,
		        HttpSession session, RedirectAttributes redirectAttributes) {

		    if(session.getAttribute("employeeId")==null) {
		        return "redirect:/employee/login";
		    }

		    String res = customRequestRepo.updateRequest(dto);

		    redirectAttributes.addFlashAttribute("msg",res);

		    return "redirect:/admin/customRequests";
		}
		//Admin view   
		@GetMapping("/viewcustomRequests")
		  public String customRequests(HttpSession session,
		                                 Model model) {

		        if (session.getAttribute("employeeId") == null) {
		            return "redirect:/employee/login";
		        }

		        model.addAttribute("requestList", customRequestRepo.getAllRequests());

		        return "admin_custom_request";
		    }


}
