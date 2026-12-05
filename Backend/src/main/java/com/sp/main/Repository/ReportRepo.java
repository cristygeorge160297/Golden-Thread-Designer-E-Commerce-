package com.sp.main.Repository;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Repository;

import com.sp.main.DTO.CustomerReportDto;
import com.sp.main.DTO.DressReportDto;
import com.sp.main.DTO.EmployeeReportDto;
import com.sp.main.DTO.OrderReportDto;
import com.sp.main.DTO.ReportSummaryDto;

import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.StoredProcedureQuery;

@Repository
public class ReportRepo {
	@PersistenceContext
    private EntityManager entityManager;
	//Report Summary
	public ReportSummaryDto getReportSummary() {

		StoredProcedureQuery query = entityManager.createStoredProcedureQuery("usp_report_summary");

		Object[] result = (Object[]) query.getSingleResult();

		ReportSummaryDto dto = new ReportSummaryDto();

		dto.setTotalCustomers((Integer) result[0]);
		dto.setTotalEmployees((Integer) result[1]);
		dto.setTotalDresses((Integer) result[2]);
		dto.setTotalOrders((Integer) result[3]);
		dto.setTotalSales(((BigDecimal) result[4]).doubleValue());

		return dto;
	}
	//customer report
	public List<CustomerReportDto> getCustomerReport() {

		StoredProcedureQuery query = entityManager.createStoredProcedureQuery("usp_report_customer");

		List<Object[]> result = query.getResultList();

		List<CustomerReportDto> list = new ArrayList<>();

		for (Object[] row : result) {

			CustomerReportDto dto = new CustomerReportDto();

			dto.setCusId((Integer) row[0]);
			dto.setCusName((String) row[1]);
			dto.setTotalOrders(((Integer) row[2]));
			dto.setCusStatus((String) row[3]);

			list.add(dto);

		}
		return list;
	}
	//dress report
	public List<DressReportDto> getDressReport() {

		StoredProcedureQuery query = entityManager.createStoredProcedureQuery("usp_report_dress");

		List<Object[]> result = query.getResultList();

		List<DressReportDto> list = new ArrayList<>();

		for (Object[] row : result) {

			DressReportDto dto = new DressReportDto();

			dto.setDressId((Integer) row[0]);
			dto.setDressName((String) row[1]);
			dto.setDressCategory((String) row[2]);
			dto.setDressPrice((BigDecimal) row[3]);
			dto.setDressStock((Integer) row[4]);
			dto.setDressStatus((String) row[5]);

			list.add(dto);
		}
		return list;
	}
	//employee report
	public List<EmployeeReportDto> getEmployeeReport() {

		StoredProcedureQuery query = entityManager.createStoredProcedureQuery("usp_report_employee");

		List<Object[]> result = query.getResultList();

		List<EmployeeReportDto> list = new ArrayList<>();

		for (Object[] row : result) {

			EmployeeReportDto dto = new EmployeeReportDto();

			dto.setEmpId((Integer) row[0]);
			dto.setEmpName((String) row[1]);
			dto.setEmpRole((String) row[2]);
			dto.setProcessedOrders(((Integer) row[3]));

			list.add(dto);
		}
		return list;
	}
	//order report
	public List<OrderReportDto> getOrderReport() {

		StoredProcedureQuery query = entityManager.createStoredProcedureQuery("usp_report_order");

		List<Object[]> result = query.getResultList();

		List<OrderReportDto> list = new ArrayList<>();

		for (Object[] row : result) {

			OrderReportDto dto = new OrderReportDto();

			dto.setOrderId((Integer) row[0]);
			dto.setCustomerName((String) row[1]);
			dto.setTotalAmount((BigDecimal) row[2]);
			dto.setOrderStatus((String) row[3]);
			dto.setProcessedEmployee((String) row[4]);

			list.add(dto);
		}
		return list;
	}
}
