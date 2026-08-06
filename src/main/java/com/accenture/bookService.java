package com.accenture;

import org.springframework.stereotype.Service;
import org.springframework.beans.factory.annotation.Autowired;
import java.util.*;

@Service
public class bookService{

    @Autowired
    bookRepository repo;

    public List<Book> getAllBooks(){
        return repo.findAll();
    }
    public Optional<Book> getBook(int id){
        return repo.findById(id);
    }
    public Book createBook(Book book){
        return repo.save(book);
    }
}
