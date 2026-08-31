package com.ecommerce.repository;
import com.ecommerce.model.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.*;
public interface ProductRepository extends JpaRepository<Product,Long>{
 List<Product> findByCategory_Id(Long categoryId);
 List<Product> findByNameContainingIgnoreCase(String name);
}
