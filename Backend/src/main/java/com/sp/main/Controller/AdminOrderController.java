package com.sp.main.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.sp.main.DTO.OrderItemDto;
import com.sp.main.Repository.OrderRepo;

import jakarta.servlet.http.HttpSession;

@Controller
@RequestMapping("/admin")
public class AdminOrderController {
	@Autowired
    private OrderRepo orderRepo;
	
	@GetMapping("/orders")
	public String viewOrders(HttpSession session, Model model) {

	    if (session.getAttribute("employeeId") == null) {
	        return "redirect:/employee/login";
	    }

	    model.addAttribute("orderList", orderRepo.getAllOrders());

	    return "emp_order";
	}

	
	@PostMapping("/order/updateStatus")
	public String updateStatus(@RequestParam("orderId") int orderId,
	                           @RequestParam("status") String status,
	                           HttpSession session, RedirectAttributes redirectAttributes) {

	    Integer employeeId =
	            (Integer) session.getAttribute("employeeId");

	    if(employeeId == null) {
	        return "redirect:/employee/login";
	    }

	    String res = orderRepo.updateOrderStatus(orderId, status, employeeId);

	    redirectAttributes.addFlashAttribute("msg", res);

	    return "redirect:/admin/orders";
	}
	
	 //admin view order
    @GetMapping("/viewOrder")
    public String viewOrder(Model model) {

    	model.addAttribute("orderList", orderRepo.getAllOrders());

        return "admin_view_order";
    }
}
