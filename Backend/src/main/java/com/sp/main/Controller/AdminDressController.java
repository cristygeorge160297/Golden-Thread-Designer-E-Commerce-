package com.sp.main.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.sp.main.DTO.DressDto;
import com.sp.main.Repository.DressRepo;

import jakarta.servlet.http.HttpSession;
import jakarta.validation.Valid;

@Controller
@RequestMapping("/admin")
public class AdminDressController {
	@Autowired
    private DressRepo dressRepo;
	
	@GetMapping("/dress/getAll")
	public String openDressPage(HttpSession session, Model model) {

	    if (session.getAttribute("employeeId") == null) {
	        return "redirect:/employee/login";
	    }
	    model.addAttribute("DressDto", new DressDto());

	    model.addAttribute("dressList", dressRepo.getAllDress());

	    return "admin_dress";
	}
	
	@PostMapping("/dress/save")
	public String saveDress(
	        @Valid @ModelAttribute("DressDto") DressDto dto,
	        BindingResult result,Model model,HttpSession session) {
		

	    if (session.getAttribute("employeeId") == null) {
	        return "redirect:/employee/login";
	    }
	    
	    if (result.hasErrors()) {
	    	
	        model.addAttribute("dressList",dressRepo.getAllDress());
	        return "admin_dress";
	    }

	    String res = dressRepo.insertDress(dto);

	    model.addAttribute("msg", res);
	    model.addAttribute("DressDto", new DressDto());
	    model.addAttribute("dressList",dressRepo.getAllDress());

	    return "admin_dress";
	}
	@GetMapping("/dress/edit/{id}")
	public String editDress(@PathVariable("id") int dressId,
	                        HttpSession session,Model model) {

	    if (session.getAttribute("employeeId") == null) {
	        return "redirect:/employee/login";
	    }

	    DressDto dto = dressRepo.getDressById(dressId);

	    model.addAttribute("DressDto", dto);
	    model.addAttribute("dressList", dressRepo.getAllDress());

	    return "admin_dress";
	}
	@PostMapping("/dress/update")
	public String updateDress(
	        @Valid @ModelAttribute("DressDto") DressDto dto,
	        BindingResult result,HttpSession session,Model model) {

	    if (session.getAttribute("employeeId") == null) {
	        return "redirect:/employee/login";
	    }

	    if (result.hasErrors()) {
	        model.addAttribute("dressList", dressRepo.getAllDress());
	        return "admin_dress";
	    }

	    String res = dressRepo.updateDress(dto);

	    model.addAttribute("msg", res);
	    model.addAttribute("DressDto", new DressDto());
	    model.addAttribute("dressList", dressRepo.getAllDress());

	    return "admin_dress";
	}
	
	@GetMapping("/dress/delete/{id}")
	public String deleteDress(@PathVariable("id") int dressId,
	                          HttpSession session, RedirectAttributes redirectAttributes) {
		
	    if (session.getAttribute("employeeId") == null) {
	        return "redirect:/employee/login";
	    }
	    String res = dressRepo.deleteDress(dressId);

	    redirectAttributes.addFlashAttribute("msg", res);

	    return "redirect:/admin/dress/getAll";
	}
	
	 //employee view dress
    @GetMapping("/viewDress")
    public String viewDress(Model model) {

    	model.addAttribute("dressList", dressRepo.getAllDress());

        return "emp_view_dress";
    }

}
