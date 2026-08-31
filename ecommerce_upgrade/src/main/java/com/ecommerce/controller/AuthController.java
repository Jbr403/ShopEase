package com.ecommerce.controller;
import com.ecommerce.model.User;
import com.ecommerce.repository.UserRepository;
import org.springframework.web.bind.annotation.*;
@RestController @RequestMapping("/api/auth") @CrossOrigin
public class AuthController {
 private final UserRepository repo;
 public AuthController(UserRepository r){repo=r;}
 @PostMapping("/register") public User register(@RequestBody User u){
  if(repo.findByEmail(u.getEmail()).isPresent()) throw new RuntimeException("Email already registered");
  return repo.save(u);
 }
 @PostMapping("/login") public User login(@RequestBody User u){
  return repo.findByEmail(u.getEmail()).filter(x->x.getPassword().equals(u.getPassword())).orElseThrow(()->new RuntimeException("Invalid email or password"));
 }
}
