package com.ecommerce.controller;
import com.ecommerce.model.*;
import com.ecommerce.repository.*;
import org.springframework.web.bind.annotation.*;
import java.util.*;
@RestController @RequestMapping("/api/orders") @CrossOrigin
public class OrderController {
 private final OrderRepository orders; private final CartItemRepository cart; private final UserRepository users;
 public OrderController(OrderRepository o,CartItemRepository c,UserRepository u){orders=o;cart=c;users=u;}
 @GetMapping("/user/{id}") public List<Order> userOrders(@PathVariable Long id){return orders.findByUser_IdOrderByCreatedAtDesc(id);}
 @GetMapping public List<Order> all(){return orders.findAll();}
 @PostMapping("/place/{userId}") public Order place(@PathVariable Long userId){
  List<CartItem> cs=cart.findByUser_Id(userId); if(cs.isEmpty()) throw new RuntimeException("Cart is empty");
  Order o=new Order();o.setUser(users.findById(userId).orElseThrow());double total=0;
  for(CartItem c:cs){OrderItem i=new OrderItem();i.setOrder(o);i.setProduct(c.getProduct());i.setQuantity(c.getQuantity());i.setPrice(c.getProduct().getPrice());o.getItems().add(i);total+=i.getPrice()*i.getQuantity();}
  o.setTotal(total);Order saved=orders.save(o);cart.deleteAll(cs);return saved;
 }
 @PutMapping("/{id}/status") public Order status(@PathVariable Long id,@RequestParam String value){Order o=orders.findById(id).orElseThrow();o.setStatus(value);return orders.save(o);}
}
