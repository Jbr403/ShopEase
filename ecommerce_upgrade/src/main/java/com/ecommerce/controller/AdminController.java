package com.ecommerce.controller;
import com.ecommerce.model.User;
import com.ecommerce.repository.UserRepository;
import org.springframework.web.bind.annotation.*;
import java.util.*;
@RestController @RequestMapping("/api/admin") @CrossOrigin
public class AdminController {
 private final UserRepository users;
 public AdminController(UserRepository u){users=u;}
 @GetMapping("/users") public List<User> users(){return users.findAll();}
}
