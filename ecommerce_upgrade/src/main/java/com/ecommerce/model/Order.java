package com.ecommerce.model;
import jakarta.persistence.*;
import java.time.LocalDateTime;
import java.util.*;
@Entity @Table(name="orders")
public class Order {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
 @ManyToOne @JoinColumn(name="user_id") private User user;
 private double total;
 private String status="PLACED";
 private LocalDateTime createdAt=LocalDateTime.now();
 @OneToMany(mappedBy="order",cascade=CascadeType.ALL) private List<OrderItem> items=new ArrayList<>();
 public Order(){}
 public Long getId(){return id;} public void setId(Long v){id=v;}
 public User getUser(){return user;} public void setUser(User v){user=v;}
 public double getTotal(){return total;} public void setTotal(double v){total=v;}
 public String getStatus(){return status;} public void setStatus(String v){status=v;}
 public LocalDateTime getCreatedAt(){return createdAt;} public void setCreatedAt(LocalDateTime v){createdAt=v;}
 public List<OrderItem> getItems(){return items;} public void setItems(List<OrderItem> v){items=v;}
}
