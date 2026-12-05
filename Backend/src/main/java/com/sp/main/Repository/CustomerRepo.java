package com.sp.main.Repository;

import java.sql.Timestamp;
import java.util.List;

import org.springframework.stereotype.Repository;

import com.sp.main.DTO.CustomerLoginDto;
import com.sp.main.DTO.CustomerLoginResponseDto;
import com.sp.main.DTO.CustomerSignUpDto;
import com.sp.main.Model.Customer;

import jakarta.persistence.EntityManager;
import jakarta.persistence.ParameterMode;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.StoredProcedureQuery;
@Repository
public class CustomerRepo {
	@PersistenceContext
	  private EntityManager entityManager;
	//sign up of customer/insert customer
	    public String insertCustomer(CustomerSignUpDto dto) {

	        StoredProcedureQuery query =
	                entityManager.createStoredProcedureQuery("usp_cus_insert");

	        query.registerStoredProcedureParameter("cus_name", String.class, ParameterMode.IN);
	        query.registerStoredProcedureParameter("cus_email", String.class, ParameterMode.IN);
	        query.registerStoredProcedureParameter("cus_phone", String.class, ParameterMode.IN);
	        query.registerStoredProcedureParameter("cus_password", String.class, ParameterMode.IN);
	        query.registerStoredProcedureParameter("cus_role", String.class, ParameterMode.IN);
	        query.registerStoredProcedureParameter("created_date", Timestamp.class, ParameterMode.IN);
	        query.registerStoredProcedureParameter("res", String.class, ParameterMode.OUT);
	        
	        query.setParameter("cus_name", dto.getCus_name());
	        query.setParameter("cus_email", dto.getCus_email());
	        query.setParameter("cus_phone", dto.getCus_phone());
	        query.setParameter("cus_password", dto.getCus_password());
	        query.setParameter("cus_role", dto.getCus_role());
	        query.setParameter("created_date",new Timestamp(System.currentTimeMillis()));

	        query.execute();
			return (String)query.getOutputParameterValue("res");
	    }
	  //login of customer
      public CustomerLoginResponseDto login(CustomerLoginDto dto) {

    	  StoredProcedureQuery query =
    		        entityManager.createStoredProcedureQuery("usp_cus_login");

    		query.registerStoredProcedureParameter("cus_phone", String.class, ParameterMode.IN);

    		query.registerStoredProcedureParameter("cus_id", Integer.class, ParameterMode.OUT);
    		query.registerStoredProcedureParameter("cus_name", String.class, ParameterMode.OUT);
    		query.registerStoredProcedureParameter("cus_role", String.class, ParameterMode.OUT);
    		query.registerStoredProcedureParameter("cus_password", String.class, ParameterMode.OUT);
    		query.registerStoredProcedureParameter("cus_status", String.class, ParameterMode.OUT);
    		query.registerStoredProcedureParameter("res", String.class, ParameterMode.OUT);

    		query.setParameter("cus_phone", dto.getCus_phone());

    		query.execute();
    		
          String res=(String)query.getOutputParameterValue("res");

          CustomerLoginResponseDto response = new CustomerLoginResponseDto();
			response.setRes(res);
			
			if ("LOGIN SUCCESSFUL".equals(res)) {
	            response.setCusId((Integer) query.getOutputParameterValue("cus_id"));
	            response.setCusName((String) query.getOutputParameterValue("cus_name"));
	            response.setCusRole((String) query.getOutputParameterValue("cus_role"));
	            response.setCusPassword((String) query.getOutputParameterValue("cus_password"));
	            response.setCusStatus((String) query.getOutputParameterValue("cus_status"));
			}
          return response;
      }
      //get By Id
      public Customer getCustomerById(int cus_id) {

          StoredProcedureQuery query =
                  entityManager.createStoredProcedureQuery("usp_cus_getById", Customer.class);

          query.registerStoredProcedureParameter("cus_id", Integer.class, ParameterMode.IN);
          query.registerStoredProcedureParameter("res", String.class, ParameterMode.OUT);

          query.setParameter("cus_id", cus_id);

          query.execute();

          List<Customer> list = query.getResultList();

          if (list.isEmpty()) {
              return null;
          }

          return list.get(0);
      }
    //update customer
      public String updateCustomer(CustomerSignUpDto dto) {

	        StoredProcedureQuery query =
	                entityManager.createStoredProcedureQuery("usp_cus_update");
	        query.registerStoredProcedureParameter("cus_id", Integer.class, ParameterMode.IN);
	        query.registerStoredProcedureParameter("cus_name", String.class, ParameterMode.IN);
	        query.registerStoredProcedureParameter("cus_email", String.class, ParameterMode.IN);
	        query.registerStoredProcedureParameter("cus_phone", String.class, ParameterMode.IN);
	        query.registerStoredProcedureParameter("cus_role", String.class, ParameterMode.IN);
	        query.registerStoredProcedureParameter("cus_status", String.class, ParameterMode.IN);
	        query.registerStoredProcedureParameter("created_date", Timestamp.class, ParameterMode.IN);
	        query.registerStoredProcedureParameter("res", String.class, ParameterMode.OUT);
	        
	        query.setParameter("cus_id", dto.getCus_id());
	        query.setParameter("cus_name", dto.getCus_name());
	        query.setParameter("cus_email", dto.getCus_email());
	        query.setParameter("cus_phone", dto.getCus_phone());
	        query.setParameter("cus_role", dto.getCus_role());
	        query.setParameter("cus_status", dto.getCus_status());
	        query.setParameter("created_date", new Timestamp(System.currentTimeMillis()));
	        
	        query.execute();
			return (String)query.getOutputParameterValue("res");
	    }
      //delete customer
      public String deleteCustomer(int cus_id) {

          StoredProcedureQuery query =
                  entityManager.createStoredProcedureQuery("usp_cus_delete", Customer.class);

          query.registerStoredProcedureParameter("cus_id", Integer.class, ParameterMode.IN);
          query.registerStoredProcedureParameter("created_date",Timestamp.class,ParameterMode.IN);
          query.registerStoredProcedureParameter("res", String.class, ParameterMode.OUT);

          query.setParameter("cus_id", cus_id);
          query.setParameter("created_date", new Timestamp(System.currentTimeMillis()));
          query.execute();
          
          return (String)query.getOutputParameterValue("res");
      }
    //get all customer
      public List<Customer> getAllCustomer() {

      	return entityManager.createStoredProcedureQuery("usp_cus_getAll",Customer.class)
           .getResultList(); 
      }
      
    //update my profile
      public String updateMyProfile(CustomerSignUpDto dto) {

	        StoredProcedureQuery query =
	                entityManager.createStoredProcedureQuery("usp_cus_updateMyProfile");
	        query.registerStoredProcedureParameter("cus_id", Integer.class, ParameterMode.IN);
	        query.registerStoredProcedureParameter("cus_name", String.class, ParameterMode.IN);
	        query.registerStoredProcedureParameter("cus_email", String.class, ParameterMode.IN);
	        query.registerStoredProcedureParameter("cus_phone", String.class, ParameterMode.IN);
	        query.registerStoredProcedureParameter("res", String.class, ParameterMode.OUT);
	        
	        query.setParameter("cus_id", dto.getCus_id());
	        query.setParameter("cus_name", dto.getCus_name());
	        query.setParameter("cus_email", dto.getCus_email());
	        query.setParameter("cus_phone", dto.getCus_phone());
	        
	        query.execute();
			return (String)query.getOutputParameterValue("res");
	    }
}



