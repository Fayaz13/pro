package com.example.bookstore.service;
import java.util.*;
import org.springframework.stereotype.Service;
import com.example.bookstore.model.Book;
@Service
public class BookService {
 private List<Book> list=new ArrayList<>();
 public List<Book> all(){return list;}
 public void save(Book u){list.add(u);} 
 public Book get(int id){return list.stream().filter(x->x.id==id).findFirst().orElse(null);}    
 public void delete(int id){list.removeIf(x->x.id==id);} 
}