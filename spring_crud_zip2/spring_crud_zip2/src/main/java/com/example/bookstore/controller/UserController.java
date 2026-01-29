package com.example.bookstore.controller;
import com.example.bookstore.model.User;
import com.example.bookstore.service.UserService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
@Controller
@RequestMapping("/users")
public class UserController {
 private final UserService service;
 public UserController(UserService s){this.service=s;}
 @GetMapping public String list(Model m){m.addAttribute("users",service.all());return "user/list";}
 @GetMapping("/add") public String add(Model m){m.addAttribute("user",new User());return "user/add";}
 @PostMapping("/save") public String save(User u){service.save(u);return "redirect:/users";}
 @GetMapping("/delete/{id}") public String delete(@PathVariable int id){service.delete(id);return "redirect:/users";} }
