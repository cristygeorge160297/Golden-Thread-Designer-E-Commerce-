package com.sp.main.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.sp.main.DTO.CartDto;
import com.sp.main.Repository.CartRepo;

import jakarta.servlet.http.HttpSession;

@Controller
@RequestMapping("/customer")
public class CustomerCartController {
	@Autowired
    private CartRepo cartRepo;
	
	// Add To Cart
	@GetMapping("/cart/add/{dressId}")
    public String addToCart(@PathVariable int dressId,HttpSession session,
                            RedirectAttributes redirectAttributes) {
		
        
		Integer customerId = (Integer) session.getAttribute("customerId");

        if (customerId == null) {
            return "redirect:/login";
        }

        String res = cartRepo.addToCart(customerId, dressId);

        switch (res) {

            case "SUCCESS":
                redirectAttributes.addFlashAttribute("msg", "Dress added to cart successfully.");
                break;

            case "QUANTITY_UPDATED":
                redirectAttributes.addFlashAttribute("msg", "Dress quantity updated.");
                break;

            case "OUT_OF_STOCK":
                redirectAttributes.addFlashAttribute("msg", "Cannot add more items. Stock limit reached.");
                break;

            case "DRESS_NOT_AVAILABLE":
                redirectAttributes.addFlashAttribute("msg", "This dress is not available.");
                break;

            default:
                redirectAttributes.addFlashAttribute("msg", res);
        }
        return "redirect:/customer/dress";
    }
	
	// View Cart
    @GetMapping("/cart")
    public String viewCart(HttpSession session,Model model) {

        Integer customerId = (Integer) session.getAttribute("customerId");

        if (customerId == null) {
            return "redirect:/login";
        }

        List<CartDto> cartList = cartRepo.getCustomerCart(customerId);

        double grandTotal = 0;

        for (CartDto cart : cartList) {
            grandTotal += cart.getTotal_price();
        }

        model.addAttribute("cartList", cartList);
        model.addAttribute("grandTotal", grandTotal);

        return "customer_cart";
    }
    
 // Increase Quantity
    @GetMapping("/cart/increase/{cartId}")
    public String increase(@PathVariable int cartId,
                           RedirectAttributes redirectAttributes) {

        String res = cartRepo.updateQuantity(cartId, "INC");

        redirectAttributes.addFlashAttribute("msg", res);

        return "redirect:/customer/cart";
    }

   
    // Decrease Quantity 
    @GetMapping("/cart/decrease/{cartId}")
    public String decrease(@PathVariable int cartId,
                           RedirectAttributes redirectAttributes) {

        String res = cartRepo.updateQuantity(cartId, "DEC");

        redirectAttributes.addFlashAttribute("msg", res);

        return "redirect:/customer/cart";
    }

    // Remove Item
    @GetMapping("/cart/remove/{cartId}")
    public String remove(@PathVariable int cartId,
                         RedirectAttributes redirectAttributes) {

        String res = cartRepo.removeCart(cartId);

        redirectAttributes.addFlashAttribute("msg", res);

        return "redirect:/customer/cart";
    }

	
}
