package com.sp.main.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.sp.main.DTO.CustomerSignUpDto;
import com.sp.main.Model.Customer;
import com.sp.main.Repository.CustomerRepo;

import jakarta.servlet.http.HttpSession;

@Controller
@RequestMapping("/customer")
public class CustomerMyProfileController {
	@Autowired
    private CustomerRepo customerRepo;

    @GetMapping("/profile")
    public String openProfile(HttpSession session, Model model) {

        Integer customerId = (Integer) session.getAttribute("customerId");

        if (customerId == null) {
            return "redirect:/loginPage";
        }

        Customer customer = customerRepo.getCustomerById(customerId);

        model.addAttribute("customer", customer);

        return "customer_profile";
    }
    
    @PostMapping("/profile/update")
    public String updateProfile(@ModelAttribute CustomerSignUpDto dto,
                                HttpSession session,
                                RedirectAttributes redirectAttributes) {

        String result = customerRepo.updateMyProfile(dto);

        if ("SUCCESS".equals(result)) {

            // Update session if customer changed their name
            session.setAttribute("customerName", dto.getCus_name());

            redirectAttributes.addFlashAttribute("success",
                    "Profile updated successfully.");

        } else {

            redirectAttributes.addFlashAttribute("error",
                    "Profile update failed.");

        }

        return "redirect:/customer/profile";
    }

}
