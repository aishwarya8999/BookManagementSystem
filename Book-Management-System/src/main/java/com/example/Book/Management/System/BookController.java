package com.example.Book.Management.System;

import com.example.Book.Management.System.model.Book;
import com.example.Book.Management.System.service.BookService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/books")
@CrossOrigin("*") // Allows your frontend to talk to your backend
public class BookController
{
    @Autowired
    BookService bookService;

    @GetMapping    // This creates the endpoint http://localhost:8090/books
    public List <Book> getAllBooks()
    {
        return bookService.getAllBooks(); // Or bookRepository.findAll()
    }

    @GetMapping("/book/{id}")
    public Book getBookById(@PathVariable Long id)
    {
        return bookService.findBookById(id);
    }

    @PostMapping("/createBook")
    public Book createBook(@RequestBody Book data)
    {
        return bookService.createBook(data);
    }

    @PutMapping("/{id}")
    public Book updateBook(@PathVariable Long id,@RequestBody Book newDetails)
    {
        return bookService.updateBook(id,newDetails);
    }

    @DeleteMapping("/delete/{id}")
    public String deleteBook(@PathVariable Long id)
    {
        return bookService.deleteBook(id);
    }

}
