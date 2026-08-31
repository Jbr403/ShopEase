package com.ecommerce.controller;
import com.ecommerce.model.*;
import com.ecommerce.repository.*;
import org.springframework.web.bind.annotation.*;
import java.util.*;
@RestController @RequestMapping("/api/cart") @CrossOrigin
public class CartController {
 private final CartItemRepository cart; private final UserRepository users; private final ProductRepository products;
 public CartController(CartItemRepository c,UserRepository u,ProductRepository p){cart=c;users=u;products=p;}
 @GetMapping("/{userId}") public List<CartItem> get(@PathVariable Long userId){return cart.findByUser_Id(userId);}
 @PostMapping("/add") public CartItem add(@RequestBody Map<String,Object> b){
  Long uid=((Number)b.get("userId")).longValue(), pid=((Number)b.get("productId")).longValue(); int q=((Number)b.getOrDefault("quantity",1)).intValue();
  CartItem x=cart.findByUser_IdAndProduct_Id(uid,pid).orElseGet(()->{CartItem n=new CartItem();n.setUser(users.findById(uid).orElseThrow());n.setProduct(products.findById(pid).orElseThrow());n.setQuantity(0);return n;});
  x.setQuantity(x.getQuantity()+q); return cart.save(x);
 }
 @PutMapping("/update") public CartItem update(@RequestBody Map<String,Object> b){
  Long uid=((Number)b.get("userId")).longValue(), pid=((Number)b.get("productId")).longValue(); int q=((Number)b.get("quantity")).intValue();
  CartItem x=cart.findByUser_IdAndProduct_Id(uid,pid).orElseThrow();
  if(q<=0){cart.delete(x);return x;} x.setQuantity(q);return cart.save(x);
 }
 @DeleteMapping("/{id}") public void remove(@PathVariable Long id){cart.deleteById(id);}
}
