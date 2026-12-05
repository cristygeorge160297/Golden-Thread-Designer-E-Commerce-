package com.sp.main.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import com.sp.main.DTO.EmployeeLoginDto;
import com.sp.main.DTO.EmployeeLoginResponseDto;
import com.sp.main.Repository.EmployeeRepo;

import jakarta.servlet.http.HttpSession;
import jakarta.validation.Valid;

@Controller
@RequestMapping("/employee")
public class EmployeeController {
	@Autowired
    private EmployeeRepo employeeRepo;

    @Autowired
    private BCryptPasswordEncoder passwordEncoder;

    @GetMapping("/login")
    public String openLoginPage(Model model) {

        model.addAttribute("EmployeeLoginDto", new EmployeeLoginDto());

        return "employee_login";
    }
    @PostMapping("/loginForm")
    public String loginEmployee(
            @Valid @ModelAttribute("EmployeeLoginDto") EmployeeLoginDto dto,
            BindingResult result,Model model, HttpSession session) {

        // Validation
        if (result.hasErrors()) {
            return "employee_login";
        }

        // Call Repository
        EmployeeLoginResponseDto response = employeeRepo.login(dto);

        // Check employee exists
        if (!"LOGIN SUCCESSFUL".equals(response.getRes())) {
            model.addAttribute("msg", "Invalid Email");
            return "employee_login";
        }

        // Verify BCrypt Password
        boolean match = passwordEncoder.matches( dto.getEmp_password(), response.getEmpPassword());

        if (!match) {
            model.addAttribute("msg", "Invalid Password");
            return "employee_login";
        }

        // Check Status
        if (!"ACTIVE".equalsIgnoreCase(response.getEmpStatus())) {
            model.addAttribute("msg", "Account is Inactive");
            return "employee_login";
        }

        // Session
        session.setAttribute("employeeId", response.getEmpId());
        session.setAttribute("employeeName", response.getEmpName());
        session.setAttribute("employeeRole", response.getEmpRole());

            return "redirect:/admin/dashboard";
      
    }
}
