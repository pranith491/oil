package com.bickynani.oilshop;
import jakarta.persistence.*;import java.time.LocalDateTime;
@Entity @Table(name="oil_orders")
public class Order {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
 private String customerEmail,oilName,orderType; private Integer quantity; private Double totalPrice;
 private LocalDateTime createdAt=LocalDateTime.now();
 public Long getId(){return id;} public String getCustomerEmail(){return customerEmail;} public void setCustomerEmail(String v){customerEmail=v;}
 public String getOilName(){return oilName;} public void setOilName(String v){oilName=v;}
 public String getOrderType(){return orderType;} public void setOrderType(String v){orderType=v;}
 public Integer getQuantity(){return quantity;} public void setQuantity(Integer v){quantity=v;}
 public Double getTotalPrice(){return totalPrice;} public void setTotalPrice(Double v){totalPrice=v;}
 public LocalDateTime getCreatedAt(){return createdAt;}
}