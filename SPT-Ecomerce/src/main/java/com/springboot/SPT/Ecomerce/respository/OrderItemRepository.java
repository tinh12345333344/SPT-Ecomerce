package com.springboot.SPT.Ecomerce.respository;

import com.springboot.SPT.Ecomerce.entity.OrderItem;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;

public interface OrderItemRepository extends JpaRepository<OrderItem , Long >, JpaSpecificationExecutor<OrderItem> {
}
