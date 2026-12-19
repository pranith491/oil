package com.bickynani.oilshop;
import org.springframework.web.bind.annotation.*;import org.springframework.http.*;import java.util.*;
@RestController @RequestMapping("/api") @CrossOrigin(origins="*")
public class ApiController {
 private final CustomerRepository customers; private final OrderRepository orders;
 public ApiController(CustomerRepository c,OrderRepository o){customers=c;orders=o;}
 record Message(String message){} record AuthResponse(String message,String email){}
 @PostMapping("/auth/register") public ResponseEntity<?> register(@RequestBody Map<String,String> body){
  String name=body.getOrDefault("name","").trim(), email=body.getOrDefault("email","").trim().toLowerCase(), password=body.getOrDefault("password","");
  if(name.isBlank()||email.isBlank()||password.length()<6)return ResponseEntity.badRequest().body(new Message("Enter name, valid email and password (minimum 6 characters)."));
  if(customers.findByEmail(email).isPresent())return ResponseEntity.status(409).body(new Message("Email already registered."));
  Customer c=new Customer();c.setName(name);c.setEmail(email);c.setPassword(password);customers.save(c);
  return ResponseEntity.ok(new Message("Account created."));
 }
 @PostMapping("/auth/login") public ResponseEntity<?> login(@RequestBody Map<String,String> body){
  String email=body.getOrDefault("email","").trim().toLowerCase(), password=body.getOrDefault("password","");
  Optional<Customer> c=customers.findByEmail(email);
  if(c.isEmpty()||!c.get().getPassword().equals(password))return ResponseEntity.status(401).body(new Message("Invalid email or password."));
  return ResponseEntity.ok(new AuthResponse("Login successful.",email));
 }
 @PostMapping("/orders") public ResponseEntity<?> createOrder(@RequestBody Order order){
  if(order.getCustomerEmail()==null||order.getOilName()==null||order.getQuantity()==null||order.getQuantity()<1||order.getTotalPrice()==null)
   return ResponseEntity.badRequest().body(new Message("Missing order details."));
  order.setCustomerEmail(order.getCustomerEmail().toLowerCase());return ResponseEntity.ok(orders.save(order));
 }
 @GetMapping("/orders/{email}") public List<Order> getOrders(@PathVariable String email){return orders.findByCustomerEmailOrderByCreatedAtDesc(email.toLowerCase());}
}