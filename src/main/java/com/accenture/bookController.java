package com.accenture;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.*;



@RestController
@RequestMapping("/books")
public class bookController{

    @Autowired
    bookService service;

    @GetMapping
    public List<Book> getAll(){
        return service.getAllBooks();
    }

    @GetMapping("/{id}")
    public Optional<Book> getOne(@PathVariable int id){
        return service.getBook(id);
    }

    @PostMapping("/addBook")
    public Book post(@RequestBody Book book){
        return service.createBook(book);
    }


}
