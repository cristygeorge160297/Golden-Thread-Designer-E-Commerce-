package com.sp.main.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import com.sp.main.Repository.ReportRepo;

@Controller
@RequestMapping("/admin")
public class AdminReportController {
	@Autowired
	private ReportRepo reportRepo;

	@GetMapping("/reports")
	public String openReportPage(Model model) {

		model.addAttribute("summary", reportRepo.getReportSummary());
		model.addAttribute("customerReports", reportRepo.getCustomerReport());
		model.addAttribute("dressReports", reportRepo.getDressReport());
		model.addAttribute("employeeReports", reportRepo.getEmployeeReport());
		model.addAttribute("orderReports", reportRepo.getOrderReport());

		return "admin_report";

	}

}
