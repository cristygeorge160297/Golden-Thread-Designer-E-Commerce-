package com.sp.main.Repository;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Repository;

import com.sp.main.DTO.CartDto;

import jakarta.persistence.EntityManager;
import jakarta.persistence.ParameterMode;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.StoredProcedureQuery;
@Repository
public class CartRepo {
	@PersistenceContext
    private EntityManager entityManager;
	
	// ================= ADD TO CART =================

    public String addToCart(int customerId, int dressId) {

        StoredProcedureQuery query =
                entityManager.createStoredProcedureQuery("usp_cart_add");

        query.registerStoredProcedureParameter("cus_id",Integer.class,ParameterMode.IN);
        query.registerStoredProcedureParameter("dress_id",Integer.class,ParameterMode.IN);
        query.registerStoredProcedureParameter("res",String.class,ParameterMode.OUT);

        query.setParameter("cus_id", customerId);
        query.setParameter("dress_id", dressId);

        query.execute();

        return (String) query.getOutputParameterValue("res");
    }

    // ================= GET CUSTOMER CART =================

    public List<CartDto> getCustomerCart(int customerId) {

        StoredProcedureQuery query =
                entityManager.createStoredProcedureQuery("usp_cart_getByCustomer");

        query.registerStoredProcedureParameter("cus_id",Integer.class,ParameterMode.IN);

        query.setParameter("cus_id", customerId);

        List<Object[]> rows = query.getResultList();

        List<CartDto> cartList = new ArrayList<>();

        for (Object[] row : rows) {

            CartDto dto = new CartDto();

            dto.setCart_id((Integer) row[0]);
            dto.setDress_id((Integer) row[1]);
            dto.setDress_name((String) row[2]);
            dto.setDress_image((String) row[3]);
            dto.setDress_price(((Number) row[4]).doubleValue());
            dto.setDress_stock((Integer) row[5]);
            dto.setQuantity((Integer) row[6]);
            dto.setTotal_price(((Number) row[7]).doubleValue());
            
            cartList.add(dto);
        }

        return cartList;
    }

    // ================= UPDATE QUANTITY =================

    public String updateQuantity(int cartId, String type) {

        StoredProcedureQuery query =
                entityManager.createStoredProcedureQuery("usp_cart_updateQty");

        query.registerStoredProcedureParameter("cart_id",Integer.class,ParameterMode.IN);
        query.registerStoredProcedureParameter("type",String.class,ParameterMode.IN);
        query.registerStoredProcedureParameter("res",String.class,ParameterMode.OUT);

        query.setParameter("cart_id", cartId);
        query.setParameter("type", type);

        query.execute();

        return (String) query.getOutputParameterValue("res");
    }

    // ================= REMOVE ITEM =================

    public String removeCart(int cartId) {

        StoredProcedureQuery query =
                entityManager.createStoredProcedureQuery("usp_cart_remove");

        query.registerStoredProcedureParameter("cart_id",Integer.class,ParameterMode.IN);
        query.registerStoredProcedureParameter("res",String.class,ParameterMode.OUT);

        query.setParameter("cart_id", cartId);

        query.execute();

        return (String) query.getOutputParameterValue("res");
    }

    // ================= CLEAR CART =================

    public void clearCart(int customerId) {

        StoredProcedureQuery query =
                entityManager.createStoredProcedureQuery("usp_cart_clear");

        query.registerStoredProcedureParameter("cus_id", Integer.class,ParameterMode.IN);

        query.setParameter("cus_id", customerId);

        query.execute();
    }
}
