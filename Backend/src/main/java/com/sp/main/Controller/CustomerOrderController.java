package com.sp.main.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import com.sp.main.DTO.CartDto;
import com.sp.main.DTO.OrderDto;
import com.sp.main.DTO.OrderItemDto;
import com.sp.main.Repository.CartRepo;
import com.sp.main.Repository.OrderRepo;

import jakarta.servlet.http.HttpSession;
import jakarta.validation.Valid;

@Controller
@RequestMapping("/customer")
public class CustomerOrderController {
	@Autowired
    private OrderRepo orderRepo;

    @Autowired
    private CartRepo cartRepo;

    // Open Checkout Page
    @GetMapping("/checkout")
    public String openCheckout(HttpSession session, Model model) {

        Integer customerId = (Integer) session.getAttribute("customerId");

        if (customerId == null) {
            return "redirect:/login";
        }

        List<CartDto> cartList = cartRepo.getCustomerCart(customerId);

        if (cartList.isEmpty()) {
            return "redirect:/customer/cart";
        }

        double grandTotal = 0;

        for (CartDto cart : cartList) {
            grandTotal += cart.getTotal_price();
        }

        model.addAttribute("OrderDto", new OrderDto());
        model.addAttribute("cartList", cartList);
        model.addAttribute("grandTotal", grandTotal);

        return "checkout";
    }
    
	@PostMapping("/placeOrder")
	public String placeOrder(@Valid @ModelAttribute("OrderDto") OrderDto dto, BindingResult result, 
			HttpSession session,Model model) {

		Integer customerId = (Integer) session.getAttribute("customerId");

		if (customerId == null) {
			return "redirect:/login";
		}

		if (result.hasErrors()) {

			List<CartDto> cartList = cartRepo.getCustomerCart(customerId);

			double grandTotal = 0;

			for (CartDto cart : cartList) {
				grandTotal += cart.getTotal_price();
			}

			model.addAttribute("cartList", cartList);
			model.addAttribute("grandTotal", grandTotal);

			return "checkout";
		}

		dto.setCus_id(customerId);

		String res = orderRepo.placeOrder(dto);

		if ("SUCCESS".equals(res)) {

			return "redirect:/customer/orders";
		}

		model.addAttribute("msg", res);

		List<CartDto> cartList = cartRepo.getCustomerCart(customerId);

		double grandTotal = 0;

		for (CartDto cart : cartList) {
			grandTotal += cart.getTotal_price();
		}

		model.addAttribute("cartList", cartList);
		model.addAttribute("grandTotal", grandTotal);

		return "checkout";
	}
    
	@GetMapping("/orders")
	public String myOrders(HttpSession session, Model model) {

		Integer customerId = (Integer) session.getAttribute("customerId");

		if (customerId == null) {
			return "redirect:/login";
		}

		model.addAttribute("orderList", orderRepo.getCustomerOrders(customerId));

		return "my_orders";
	}
	
	@GetMapping("/order/details/{id}")
	public String viewOrderDetails(@PathVariable("id") int orderId, 
			HttpSession session, Model model) {

		if (session.getAttribute("customerId") == null) {
			return "redirect:/login";
		}

		List<OrderItemDto> itemList = orderRepo.getOrderItems(orderId);

		if (itemList.isEmpty()) {
			return "redirect:/customer/orders";
		}

		model.addAttribute("itemList", itemList);

		// First row contains order information
		model.addAttribute("order", itemList.get(0));

		return "order_details";
	}
	//track order
	@GetMapping("/track/{id}")
	public String trackOrder(@PathVariable("id") Integer orderId,
	                         Model model) {
		
	    OrderDto order = orderRepo.getOrderById(orderId);
	
	    model.addAttribute("order", order);

	    return "track_order";
	}
}




