package com.sp.main.Repository;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Repository;

import com.sp.main.DTO.CustomRequestDto;

import jakarta.persistence.EntityManager;
import jakarta.persistence.ParameterMode;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.StoredProcedureQuery;

@Repository
public class CustomRequestRepo {
	 @PersistenceContext
	 private EntityManager entityManager;
	 //customer-insert custom request
	 public String insertRequest(CustomRequestDto dto) {

		    StoredProcedureQuery query =
		            entityManager.createStoredProcedureQuery("usp_custom_request_insert");

		    query.registerStoredProcedureParameter("cus_id", Integer.class, ParameterMode.IN);
		    query.registerStoredProcedureParameter("request_title", String.class, ParameterMode.IN);
		    query.registerStoredProcedureParameter("request_description", String.class, ParameterMode.IN);
		    query.registerStoredProcedureParameter("reference_image", String.class, ParameterMode.IN);
		    query.registerStoredProcedureParameter("preferred_color", String.class, ParameterMode.IN);
		    query.registerStoredProcedureParameter("preferred_size", String.class, ParameterMode.IN);

		    query.registerStoredProcedureParameter("res", String.class, ParameterMode.OUT);

		    query.setParameter("cus_id", dto.getCus_id());
		    query.setParameter("request_title", dto.getRequest_title());
		    query.setParameter("request_description", dto.getRequest_description());
		    query.setParameter("reference_image", dto.getReference_image());
		    query.setParameter("preferred_color", dto.getPreferred_color());
		    query.setParameter("preferred_size", dto.getPreferred_size());

		    query.execute();

		    return (String) query.getOutputParameterValue("res");
		}
	 	//customer-get his custom request
		public List<CustomRequestDto> getMyRequests(int customerId) {

			StoredProcedureQuery query = entityManager.createStoredProcedureQuery("usp_custom_request_getByCustomer");

			query.registerStoredProcedureParameter("cus_id", Integer.class, ParameterMode.IN);

			query.setParameter("cus_id", customerId);

			List<Object[]> rows = query.getResultList();

			List<CustomRequestDto> requestList = new ArrayList<>();

			for (Object[] row : rows) {

				CustomRequestDto dto = new CustomRequestDto();

				dto.setRequest_id((Integer) row[0]);
				dto.setCus_id((Integer) row[1]);
				dto.setRequest_title((String) row[2]);
				dto.setRequest_description((String) row[3]);
				dto.setReference_image((String) row[4]);
				dto.setPreferred_color((String) row[5]);
				dto.setPreferred_size((String) row[6]);
				dto.setFinal_price(row[7] == null ? null : ((Number) row[7]).doubleValue());
				dto.setExpected_delivery_date((LocalDate) row[8]);
				dto.setRequest_status((String) row[9]);
				dto.setCreated_date((LocalDateTime) row[10]);

				requestList.add(dto);
			}

			return requestList;
		}
		//employee-get all
		public List<CustomRequestDto> getAllRequests() {

		    StoredProcedureQuery query =
		            entityManager.createStoredProcedureQuery("usp_custom_request_getAll");

		    List<Object[]> rows = query.getResultList();

		    List<CustomRequestDto> requestList = new ArrayList<>();

		    for (Object[] row : rows) {

		        CustomRequestDto dto = new CustomRequestDto();

		        dto.setRequest_id((Integer) row[0]);
		        dto.setCus_id((Integer) row[1]);
		        dto.setCus_name((String) row[2]);
		        dto.setCus_phone((String) row[3]);
		        dto.setRequest_title((String) row[4]);
		        dto.setRequest_description((String) row[5]);
		        dto.setReference_image((String) row[6]);
		        dto.setPreferred_color((String) row[7]);
		        dto.setPreferred_size((String) row[8]);
		        dto.setFinal_price(row[9] == null ? null : ((Number) row[9]).doubleValue());
		        dto.setExpected_delivery_date((LocalDate) row[10]);
		        dto.setRequest_status((String) row[11]);
		        dto.setCreated_date((LocalDateTime) row[12]);

		        requestList.add(dto);
		    }
		    return requestList;
		}
		//employee get by id
		public CustomRequestDto getRequestById(int requestId) {

			StoredProcedureQuery query = entityManager.createStoredProcedureQuery("usp_custom_request_getById");

			query.registerStoredProcedureParameter("request_id", Integer.class, ParameterMode.IN);

			query.setParameter("request_id", requestId);

		    Object[] row = (Object[]) query.getSingleResult();

		    CustomRequestDto dto = new CustomRequestDto();

		    dto.setRequest_id((Integer) row[0]);
		    dto.setCus_id((Integer) row[1]);
		    dto.setCus_name((String) row[2]);
		    dto.setCus_phone((String) row[3]);
		    dto.setRequest_title((String) row[4]);
		    dto.setRequest_description((String) row[5]);
		    dto.setReference_image((String) row[6]);
		    dto.setPreferred_color((String) row[7]);
		    dto.setPreferred_size((String) row[8]);
		    dto.setFinal_price(row[9] == null ? null : ((Number) row[9]).doubleValue());
		    dto.setExpected_delivery_date((LocalDate) row[10]);
		    dto.setRequest_status((String) row[11]);
		    dto.setCreated_date((LocalDateTime) row[12]);

		    return dto;
		}
		//employee update request
		public String updateRequest(CustomRequestDto dto) {

		    StoredProcedureQuery query =
		            entityManager.createStoredProcedureQuery("usp_custom_request_update");

		    query.registerStoredProcedureParameter("request_id", Integer.class, ParameterMode.IN);
		    query.registerStoredProcedureParameter("final_price", Double.class, ParameterMode.IN);
		    query.registerStoredProcedureParameter("expected_delivery_date", LocalDate.class, ParameterMode.IN);
		    query.registerStoredProcedureParameter("request_status", String.class, ParameterMode.IN);

		    query.registerStoredProcedureParameter("res", String.class, ParameterMode.OUT);

		    query.setParameter("request_id", dto.getRequest_id());
		    query.setParameter("final_price", dto.getFinal_price());
		    query.setParameter("expected_delivery_date", dto.getExpected_delivery_date());
		    query.setParameter("request_status", dto.getRequest_status());

		    query.execute();

		    return (String) query.getOutputParameterValue("res");
		}
	}
