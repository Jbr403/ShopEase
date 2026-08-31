package com.ecommerce.repository;
import com.ecommerce.model.*;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.*;
public interface CartItemRepository extends JpaRepository<CartItem,Long>{
 List<CartItem> findByUser_Id(Long userId);
 Optional<CartItem> findByUser_IdAndProduct_Id(Long userId,Long productId);
}
