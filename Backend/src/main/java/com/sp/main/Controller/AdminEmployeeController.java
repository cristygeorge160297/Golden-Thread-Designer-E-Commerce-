package com.sp.main.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.sp.main.DTO.EmployeeDto;
import com.sp.main.Repository.EmployeeRepo;

import jakarta.servlet.http.HttpSession;
import jakarta.validation.Valid;

@Controller
@RequestMapping("/admin")
public class AdminEmployeeController {
	@Autowired
	private EmployeeRepo employeeRepo;
	 @Autowired
	 private BCryptPasswordEncoder passwordEncoder;
	 
	@GetMapping("/employeePage")
	public String manageEmployee(HttpSession session, Model model) {

	    if (session.getAttribute("employeeId") == null) {
	        return "redirect:/employee/login";
	    }

	    if (!"ADMIN".equals(session.getAttribute("employeeRole"))) {
	        return "redirect:/employee/dashboard";
	    }

	    model.addAttribute("EmployeeDto", new EmployeeDto());
	    model.addAttribute("employeeList",employeeRepo.getAllEmployee());

	    return "admin_employee";
	}
	
	@PostMapping("/save")
	public String saveEmployee(
	        @Valid @ModelAttribute("EmployeeDto") EmployeeDto dto,
	        BindingResult result,Model model,
	        HttpSession session) {

	    if (session.getAttribute("employeeId") == null) {

	        return "redirect:/employee/login";
	    }

	    if (result.hasErrors()) {
	        model.addAttribute("employeeList", employeeRepo.getAllEmployee());
	        return "employee_manage";
	    }

	    dto.setEmp_role("EMPLOYEE");
	    dto.setEmp_status("ACTIVE");
	    dto.setEmp_password( passwordEncoder.encode(dto.getEmp_password()));

	    String res = employeeRepo.insertEmployee(dto);

	    model.addAttribute("msg", res);
	    model.addAttribute("EmployeeDto",new EmployeeDto());
	    model.addAttribute("employeeList",employeeRepo.getAllEmployee());

	    return "admin_employee";
	}
	
	@GetMapping("/edit/{id}")
	public String editEmployee(@PathVariable int id,
	                           HttpSession session,Model model) {

	    if (session.getAttribute("employeeId") == null) {
	        return "redirect:/employee/login";
	    }

	    model.addAttribute("EmployeeDto", employeeRepo.getEmployeeById(id));
	    model.addAttribute("employeeList", employeeRepo.getAllEmployee());

	    return "admin_employee";
	}
	@PostMapping("/update")
	public String updateEmployee(
	        @ModelAttribute("EmployeeDto") EmployeeDto dto,
	        Model model,HttpSession session) {

	    if (session.getAttribute("employeeId") == null) {
	        return "redirect:/employee/login";
	    }
	    dto.setEmp_role("EMPLOYEE");
	    String res = employeeRepo.updateEmployee(dto);

	    model.addAttribute("msg", res);
	    model.addAttribute("EmployeeDto",new EmployeeDto());
	    model.addAttribute("employeeList", employeeRepo.getAllEmployee());

	    return "admin_employee";
	}
	@GetMapping("/delete/{id}")
	public String deleteEmployee(@PathVariable int id,
	                             RedirectAttributes redirectAttributes,HttpSession session) {

	    if (session.getAttribute("employeeId") == null) {
	        return "redirect:/employee/login";
	    }

	    String res = employeeRepo.deleteEmployee(id);
	    redirectAttributes.addFlashAttribute("msg", res);
	    return "redirect:/admin/employeePage";
	}
}
