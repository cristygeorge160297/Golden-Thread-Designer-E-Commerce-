package com.sp.main.Repository;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Repository;

import com.sp.main.DTO.DressDto;

import jakarta.persistence.EntityManager;
import jakarta.persistence.ParameterMode;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.StoredProcedureQuery;

@Repository
public class DressRepo {
	 @PersistenceContext
	 private EntityManager entityManager;
	 
	 public String insertDress(DressDto dto) {

		    StoredProcedureQuery query =
		            entityManager.createStoredProcedureQuery("usp_dress_insert");

		    query.registerStoredProcedureParameter("dress_name", String.class, ParameterMode.IN);
		    query.registerStoredProcedureParameter("dress_category", String.class, ParameterMode.IN);
		    query.registerStoredProcedureParameter("dress_price", Double.class, ParameterMode.IN);
		    query.registerStoredProcedureParameter("dress_description", String.class, ParameterMode.IN);
		    query.registerStoredProcedureParameter("dress_image", String.class, ParameterMode.IN);
		    query.registerStoredProcedureParameter("dress_stock", Integer.class, ParameterMode.IN);
		    query.registerStoredProcedureParameter("dress_size", String.class, ParameterMode.IN);
		    query.registerStoredProcedureParameter("dress_color", String.class, ParameterMode.IN);

		    query.registerStoredProcedureParameter("res", String.class, ParameterMode.OUT);
		   

		    query.setParameter("dress_name", dto.getDress_name());
		    query.setParameter("dress_category", dto.getDress_category());
		    query.setParameter("dress_price", dto.getDress_price());
		    query.setParameter("dress_description", dto.getDress_description());
		    query.setParameter("dress_image", dto.getDress_image());
		    query.setParameter("dress_stock", dto.getDress_stock());
		    query.setParameter("dress_size", dto.getDress_size());
		    query.setParameter("dress_color", dto.getDress_color());
		    

		    query.execute();

		    return (String) query.getOutputParameterValue("res");
		}
	 
	 public List<DressDto> getAllDress() {

	     StoredProcedureQuery query =
	             entityManager.createStoredProcedureQuery("usp_dress_getall");

	     List<Object[]> rows = query.getResultList();

	     List<DressDto> dressList = new ArrayList<>();

	     for (Object[] row : rows) {

	         DressDto dto = new DressDto();

	         dto.setDress_id((Integer) row[0]);
	         dto.setDress_name((String) row[1]);
	         dto.setDress_category((String) row[2]);
	         dto.setDress_size((String) row[3]);
	         dto.setDress_color((String) row[4]);
	         dto.setDress_price(((Number) row[5]).doubleValue());
	         dto.setDress_stock((Integer) row[6]);
	         dto.setDress_description((String) row[7]);
	         dto.setDress_image((String) row[8]);
	         dto.setDress_status((String) row[9]);
	         dto.setCreated_date((LocalDateTime) row[10]);

	         dressList.add(dto);
	     }

	     return dressList;
	 }
	 public DressDto getDressById(int dressId) {

		    StoredProcedureQuery query =
		            entityManager.createStoredProcedureQuery("usp_dress_getbyid");

		    query.registerStoredProcedureParameter("dress_id",
		            Integer.class,
		            ParameterMode.IN);

		    query.setParameter("dress_id", dressId);

		    Object[] row = (Object[]) query.getSingleResult();

		    DressDto dto = new DressDto();

		    dto.setDress_id((Integer) row[0]);
		    dto.setDress_name((String) row[1]);
		    dto.setDress_category((String) row[2]);
		    dto.setDress_size((String) row[3]);
		    dto.setDress_color((String) row[4]);
		    dto.setDress_price(((Number) row[5]).doubleValue());
		    dto.setDress_stock((Integer) row[6]);
		    dto.setDress_description((String) row[7]);
		    dto.setDress_image((String) row[8]);
		    dto.setDress_status((String) row[9]);

		    return dto;
		}
	 
	 public String updateDress(DressDto dto) {

		    StoredProcedureQuery query =
		            entityManager.createStoredProcedureQuery("usp_dress_update");

		    query.registerStoredProcedureParameter("dress_id", Integer.class, ParameterMode.IN);
		    query.registerStoredProcedureParameter("dress_name", String.class, ParameterMode.IN);
		    query.registerStoredProcedureParameter("dress_category", String.class, ParameterMode.IN);
		    query.registerStoredProcedureParameter("dress_price", Double.class, ParameterMode.IN);
		    query.registerStoredProcedureParameter("dress_description", String.class, ParameterMode.IN);
		    query.registerStoredProcedureParameter("dress_image", String.class, ParameterMode.IN);
		    query.registerStoredProcedureParameter("dress_stock", Integer.class, ParameterMode.IN);
		    query.registerStoredProcedureParameter("dress_status", String.class, ParameterMode.IN);
		    query.registerStoredProcedureParameter("dress_size", String.class, ParameterMode.IN);
		    query.registerStoredProcedureParameter("dress_color", String.class, ParameterMode.IN);
		    query.registerStoredProcedureParameter("res", String.class, ParameterMode.OUT);


		    query.setParameter("dress_id", dto.getDress_id());
		    query.setParameter("dress_name", dto.getDress_name());
		    query.setParameter("dress_category", dto.getDress_category());
		    query.setParameter("dress_price", dto.getDress_price());
		    query.setParameter("dress_description", dto.getDress_description());
		    query.setParameter("dress_image", dto.getDress_image());
		    query.setParameter("dress_stock", dto.getDress_stock());
		    query.setParameter("dress_status", dto.getDress_status());
		    query.setParameter("dress_size", dto.getDress_size());
		    query.setParameter("dress_color", dto.getDress_color());
		    

		    query.execute();

		    return (String) query.getOutputParameterValue("res");
		}
	 public String deleteDress(int dressId) {

		    StoredProcedureQuery query =
		            entityManager.createStoredProcedureQuery("usp_dress_delete");

		    query.registerStoredProcedureParameter("dress_id",Integer.class,ParameterMode.IN);
		    query.registerStoredProcedureParameter("res",String.class,ParameterMode.OUT);

		    query.setParameter("dress_id", dressId);

		    query.execute();

		    return (String) query.getOutputParameterValue("res");
		}
}
