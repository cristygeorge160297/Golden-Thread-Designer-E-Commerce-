package com.sp.main.Repository;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Repository;

import com.sp.main.DTO.OrderDto;
import com.sp.main.DTO.OrderItemDto;

import jakarta.persistence.EntityManager;
import jakarta.persistence.ParameterMode;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.StoredProcedureQuery;

@Repository
public class OrderRepo {
	 @PersistenceContext
	 private EntityManager entityManager;
	 //place order
		public String placeOrder(OrderDto dto) {

			StoredProcedureQuery query = entityManager.createStoredProcedureQuery("usp_order_place");

			query.registerStoredProcedureParameter("cus_id", Integer.class, ParameterMode.IN);
			query.registerStoredProcedureParameter("delivery_address", String.class, ParameterMode.IN);
			query.registerStoredProcedureParameter("contact_number", String.class, ParameterMode.IN);
			query.registerStoredProcedureParameter("res", String.class, ParameterMode.OUT);

			query.setParameter("cus_id", dto.getCus_id());
			query.setParameter("delivery_address", dto.getDelivery_address());
			query.setParameter("contact_number", dto.getContact_number());

			query.execute();

			return (String) query.getOutputParameterValue("res");
		}
		//get list of order-customer
		public List<OrderDto> getCustomerOrders(int customerId) {

			StoredProcedureQuery query = entityManager.createStoredProcedureQuery("usp_order_getByCustomer");

			query.registerStoredProcedureParameter("cus_id", Integer.class, ParameterMode.IN);

			query.setParameter("cus_id", customerId);

			List<Object[]> rows = query.getResultList();

			List<OrderDto> orderList = new ArrayList<>();

			for (Object[] row : rows) {

				OrderDto dto = new OrderDto();

				dto.setOrder_id((Integer) row[0]);
				dto.setOrder_date((LocalDateTime) row[1]);
				dto.setTotal_amount(((Number) row[2]).doubleValue());
				dto.setDelivery_address((String) row[3]);
				dto.setContact_number((String) row[4]);
				dto.setOrder_status((String) row[5]);

				orderList.add(dto);
			}

			return orderList;
		}
		//view detail-customer
		public List<OrderItemDto> getOrderItems(int orderId) {

			StoredProcedureQuery query = entityManager.createStoredProcedureQuery("usp_order_getItems");

			query.registerStoredProcedureParameter("order_id", Integer.class, ParameterMode.IN);

			query.setParameter("order_id", orderId);

			List<Object[]> rows = query.getResultList();

			List<OrderItemDto> itemList = new ArrayList<>();

			for (Object[] row : rows) {

				OrderItemDto dto = new OrderItemDto();

				dto.setOrder_item_id((Integer) row[0]);
				dto.setOrder_id((Integer) row[1]);
				dto.setDress_id((Integer) row[2]);
				dto.setDress_name((String) row[3]);
				dto.setDress_price(((Number) row[4]).doubleValue());
				dto.setQuantity((Integer) row[5]);
				dto.setTotal_price(((Number) row[6]).doubleValue());

				dto.setOrder_date((LocalDateTime) row[7]);
				dto.setOrder_status((String) row[8]);
				dto.setDelivery_address((String) row[9]);
				dto.setContact_number((String) row[10]);
				dto.setTotal_amount(((Number) row[11]).doubleValue());

				dto.setDress_image((String) row[12]);

				itemList.add(dto);
			}

			return itemList;
		}
		
		//customer track order
				public OrderDto getOrderById(int orderId) {
					System.out.println("Searching Order ID: " + orderId);

				    StoredProcedureQuery query =
				            entityManager.createStoredProcedureQuery("usp_order_getById");

				    query.registerStoredProcedureParameter("order_id", Integer.class, ParameterMode.IN);
				    query.registerStoredProcedureParameter("res", String.class, ParameterMode.OUT);

				    query.setParameter("order_id", orderId);

				    query.execute();

				    List<Object[]> list = query.getResultList();

				    if (list.isEmpty()) {
				        return null;
				    }

				    Object[] row = list.get(0);

				    OrderDto dto = new OrderDto();

				    dto.setOrder_id((Integer) row[0]);
				    dto.setCus_id((Integer) row[1]);
				    dto.setOrder_date((LocalDateTime) row[2]);
				    dto.setTotal_amount(((Number) row[3]).doubleValue());
				    dto.setDelivery_address((String) row[4]);
				    dto.setContact_number((String) row[5]);
				    dto.setOrder_status((String) row[6]);
				    dto.setProcessed_by((Integer) row[7]);
				    dto.setProcessed_date((LocalDateTime) row[8]);

				    return dto;
				}
		//get all -employee and admin
		public List<OrderDto> getAllOrders() {

		    StoredProcedureQuery query =
		            entityManager.createStoredProcedureQuery("usp_order_getAll");

		    List<Object[]> rows = query.getResultList();

		    List<OrderDto> orderList = new ArrayList<>();

		    for (Object[] row : rows) {

		        OrderDto dto = new OrderDto();

		        dto.setOrder_id((Integer) row[0]);
		        dto.setCus_id((Integer) row[1]);
		        dto.setCus_name((String) row[2]);
		        dto.setCus_phone((String) row[3]);
		        dto.setTotal_amount(((Number) row[4]).doubleValue());
		        dto.setDelivery_address((String) row[5]);
		        dto.setContact_number((String) row[6]);
		        dto.setOrder_status((String) row[7]);
		        dto.setOrder_date((LocalDateTime) row[8]);
		        dto.setProcessed_by( row[9] == null ? null : (Integer) row[9]);
		        dto.setProcessed_date((LocalDateTime) row[10]);

		        orderList.add(dto);
		    }

		    return orderList;
		}
		//updateStatus
		public String updateOrderStatus(int orderId, String status, int employeeId) {

			StoredProcedureQuery query = entityManager.createStoredProcedureQuery("usp_order_updateStatus");

			query.registerStoredProcedureParameter("order_id", Integer.class, ParameterMode.IN);
			query.registerStoredProcedureParameter("order_status", String.class, ParameterMode.IN);
			query.registerStoredProcedureParameter("processed_by", Integer.class, ParameterMode.IN);

			query.registerStoredProcedureParameter("res", String.class, ParameterMode.OUT);

			query.setParameter("order_id", orderId);
			query.setParameter("order_status", status);
			query.setParameter("processed_by", employeeId);

			query.execute();

			return (String) query.getOutputParameterValue("res");
		}
		
	}
