package com.example.Book.Management.System.service;

import com.example.Book.Management.System.model.Book;
import com.example.Book.Management.System.repository.BookRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class BookService
{
    @Autowired
    BookRepository bookRepository;

    public Book createBook(Book data)
    {
        Book newbook = new Book();
        newbook.setTitle(data.getTitle());
        newbook.setAuthor(data.getAuthor());
        newbook.setPublishedyear(data.getPublishedyear());
        newbook.setPrice(data.getPrice());
        bookRepository.save(newbook);
        return newbook;

    }

    public Book findBookById(Long id)
    {
       return bookRepository.findById(id).get();

    }

    public Book updateBook(Long id, Book newDetails)
    {
       Book existingBook = bookRepository.findById(id).get();
       existingBook.setTitle(newDetails.getTitle());
       existingBook.setAuthor(newDetails.getAuthor());
       existingBook.setPublishedyear(newDetails.getPublishedyear());
       existingBook.setPrice(newDetails.getPrice());
       bookRepository.save(existingBook);
       return existingBook;
    }

    public String deleteBook(Long id)
    {
        bookRepository.deleteById(id);
        return "Deleted Book by id" +id;
    }

    public List <Book> getAllBooks()
    {
        return bookRepository.findAll();

    }
}
