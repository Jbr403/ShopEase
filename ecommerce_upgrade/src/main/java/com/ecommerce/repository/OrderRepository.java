package com.ecommerce.repository;
import com.ecommerce.model.Order;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.*;
public interface OrderRepository extends JpaRepository<Order,Long>{
 List<Order> findByUser_IdOrderByCreatedAtDesc(Long userId);
}
