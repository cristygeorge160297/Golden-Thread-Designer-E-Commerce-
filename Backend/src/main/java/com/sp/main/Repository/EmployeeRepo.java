package com.sp.main.Repository;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Repository;

import com.sp.main.DTO.EmployeeDto;
import com.sp.main.DTO.EmployeeLoginDto;
import com.sp.main.DTO.EmployeeLoginResponseDto;
import com.sp.main.Model.Employee;

import jakarta.persistence.EntityManager;
import jakarta.persistence.ParameterMode;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.StoredProcedureQuery;

@Repository
public class EmployeeRepo {
	 @PersistenceContext
	 private EntityManager entityManager;
	 
	 public String insertEmployee(EmployeeDto dto) {

		    StoredProcedureQuery query =
		            entityManager.createStoredProcedureQuery("usp_emp_insert");

		    query.registerStoredProcedureParameter("emp_name", String.class, ParameterMode.IN);
		    query.registerStoredProcedureParameter("emp_email", String.class, ParameterMode.IN);
		    query.registerStoredProcedureParameter("emp_phone", String.class, ParameterMode.IN);
		    query.registerStoredProcedureParameter("emp_password", String.class, ParameterMode.IN);
		    query.registerStoredProcedureParameter("emp_role", String.class, ParameterMode.IN);

		    query.registerStoredProcedureParameter("res", String.class, ParameterMode.OUT);

		    query.setParameter("emp_name", dto.getEmp_name());
		    query.setParameter("emp_email", dto.getEmp_email());
		    query.setParameter("emp_phone", dto.getEmp_phone());
		    query.setParameter("emp_password", dto.getEmp_password());
		    query.setParameter("emp_role", dto.getEmp_role());

		    query.execute();

		    return (String) query.getOutputParameterValue("res");
		}
	 
	 public EmployeeLoginResponseDto login(EmployeeLoginDto dto) {

		    StoredProcedureQuery query =
		            entityManager.createStoredProcedureQuery("usp_emp_login");

		    query.registerStoredProcedureParameter("emp_email", String.class, ParameterMode.IN);

		    query.registerStoredProcedureParameter("emp_id", Integer.class, ParameterMode.OUT);
		    query.registerStoredProcedureParameter("emp_name", String.class, ParameterMode.OUT);
		    query.registerStoredProcedureParameter("emp_role", String.class, ParameterMode.OUT);
		    query.registerStoredProcedureParameter("emp_password", String.class, ParameterMode.OUT);
		    query.registerStoredProcedureParameter("emp_status", String.class, ParameterMode.OUT);

		    query.registerStoredProcedureParameter("res", String.class, ParameterMode.OUT);

		    query.setParameter("emp_email", dto.getEmp_email());

		    query.execute();

		    EmployeeLoginResponseDto response = new EmployeeLoginResponseDto();

		    response.setRes((String) query.getOutputParameterValue("res"));

		    if ("LOGIN SUCCESSFUL".equals(response.getRes())) {

		        response.setEmpId((Integer) query.getOutputParameterValue("emp_id"));
		        response.setEmpName((String) query.getOutputParameterValue("emp_name"));
		        response.setEmpRole((String) query.getOutputParameterValue("emp_role"));
		        response.setEmpPassword((String) query.getOutputParameterValue("emp_password"));
		        response.setEmpStatus((String) query.getOutputParameterValue("emp_status"));
		    }

		    return response;
		}
	 
	 //get All -we not need password we use map and get only the needed fields
	 public List<EmployeeDto> getAllEmployee() {

		 StoredProcedureQuery query =
		            entityManager.createStoredProcedureQuery("usp_emp_getall");

		    List<Object[]> rows = query.getResultList();

		    List<EmployeeDto> employeeList = new ArrayList<>();

		    for (Object[] row : rows) {

		        EmployeeDto dto = new EmployeeDto();

		        dto.setEmp_id((Integer) row[0]);
		        dto.setEmp_name((String) row[1]);
		        dto.setEmp_email((String) row[2]);
		        dto.setEmp_phone((String) row[3]);
		        dto.setEmp_role((String) row[4]);
		        dto.setEmp_status((String) row[5]);

		        employeeList.add(dto);
		    }

		    return employeeList;
	 }
	 //get by id
	 public EmployeeDto getEmployeeById(int empId) {

		    StoredProcedureQuery query =
		            entityManager.createStoredProcedureQuery("usp_emp_getbyid");

		    query.registerStoredProcedureParameter("emp_id",Integer.class, ParameterMode.IN);

		    query.setParameter("emp_id", empId);

		    Object[] obj = (Object[]) query.getSingleResult();

		    EmployeeDto dto = new EmployeeDto();

		    dto.setEmp_id((Integer) obj[0]);
		    dto.setEmp_name((String) obj[1]);
		    dto.setEmp_email((String) obj[2]);
		    dto.setEmp_phone((String) obj[3]);
		    dto.setEmp_role((String) obj[4]);
		    dto.setEmp_status((String) obj[5]);

		    return dto;
		}
	 //update all
	 public String updateEmployee(EmployeeDto dto) {

		    StoredProcedureQuery query =
		            entityManager.createStoredProcedureQuery("usp_emp_update");

		    query.registerStoredProcedureParameter("emp_id", Integer.class, ParameterMode.IN);
		    query.registerStoredProcedureParameter("emp_name", String.class, ParameterMode.IN);
		    query.registerStoredProcedureParameter("emp_email", String.class, ParameterMode.IN);
		    query.registerStoredProcedureParameter("emp_phone", String.class, ParameterMode.IN);
		    query.registerStoredProcedureParameter("emp_role", String.class, ParameterMode.IN);
		    query.registerStoredProcedureParameter("emp_status", String.class, ParameterMode.IN);

		    query.registerStoredProcedureParameter("res", String.class, ParameterMode.OUT);

		    query.setParameter("emp_id", dto.getEmp_id());
		    query.setParameter("emp_name", dto.getEmp_name());
		    query.setParameter("emp_email", dto.getEmp_email());
		    query.setParameter("emp_phone", dto.getEmp_phone());
		    query.setParameter("emp_role", dto.getEmp_role());
		    query.setParameter("emp_status", dto.getEmp_status());

		    query.execute();

		    return (String) query.getOutputParameterValue("res");
		}
	 //delete
	 public String deleteEmployee(int empId) {

		    StoredProcedureQuery query =
		            entityManager.createStoredProcedureQuery("usp_emp_delete");

		    query.registerStoredProcedureParameter("emp_id", Integer.class, ParameterMode.IN);

		    query.registerStoredProcedureParameter("res", String.class, ParameterMode.OUT);

		    query.setParameter("emp_id", empId);

		    query.execute();

		    return (String) query.getOutputParameterValue("res");
		}
}
