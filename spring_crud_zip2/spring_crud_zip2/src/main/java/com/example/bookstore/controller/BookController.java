package com.example.bookstore.controller;
import com.example.bookstore.model.Book;
import com.example.bookstore.service.BookService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
@Controller
@RequestMapping("/books")
public class BookController {
 private final BookService service;
 public BookController(BookService s){this.service=s;}
 @GetMapping public String list(Model m){m.addAttribute("books",service.all());return "book/list";}
 @GetMapping("/add") public String add(Model m){m.addAttribute("book",new Book());return "book/add";}
 @PostMapping("/save") public String save(Book u){service.save(u);return "redirect:/books";}
 @GetMapping("/delete/{id}") public String delete(@PathVariable int id){service.delete(id);return "redirect:/books";} }
