package com.example.bookstore.service;
import java.util.*;
import org.springframework.stereotype.Service;
import com.example.bookstore.model.User;
@Service
public class UserService {
 private List<User> list=new ArrayList<>();
 public List<User> all(){return list;}
 public void save(User u){list.add(u);} 
 public User get(int id){return list.stream().filter(x->x.id==id).findFirst().orElse(null);}    
 public void delete(int id){list.removeIf(x->x.id==id);} 
}