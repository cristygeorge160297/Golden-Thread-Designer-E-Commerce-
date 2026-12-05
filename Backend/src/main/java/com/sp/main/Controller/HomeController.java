package com.sp.main.Controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
@Controller
public class HomeController {
	@GetMapping("/Home")
	public String OpenHomePage() {
		return "Home";
	}
}
