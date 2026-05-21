package com.example.BookApplication.controller;

import com.example.BookApplication.Service.BookService;
import com.example.BookApplication.entities.Book;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/book/v1")
public class BookController {

    private final BookService bookService ;

    @Autowired
    public BookController(BookService bookService) {
        this.bookService = bookService;
    }


    @PostMapping("/addBook")
    public ResponseEntity<Book> addBook(@RequestBody Book book) {
        Book savedBook = bookService.addBook(book);
        return ResponseEntity.ok(savedBook);
    }


    @GetMapping("/getBook/{BookName}")
    public ResponseEntity<Book> getBookByName(@PathVariable("BookName") String name) {
        final Book bookByName = bookService.getBookByName(name) ;
        return ResponseEntity.ok(bookByName);

    }

    @GetMapping("/getAllBooks")
    public ResponseEntity<List<Book>> getAllBooks(){
        List<Book> books = bookService.getAllBooks();
        return ResponseEntity.ok(books);

    }

    @GetMapping("/getBooksById/{id}")
    public ResponseEntity<Book> getBookById(@PathVariable("id") Integer id) {
        final Book bookById = bookService.getBookById(id);
        return ResponseEntity.ok(bookById);
    }


    @PutMapping("/updateBook")
    public ResponseEntity<Book> updateBook(@RequestBody Book book) {
        Book updateBook = bookService.updateBook(book);
        return ResponseEntity.ok(updateBook);
    }

    @DeleteMapping("/deleteBook/{id}")
    public ResponseEntity<Void> deleteBook(@PathVariable("id") Integer id) {

        bookService.deleteBook(id);

        return ResponseEntity.ok().build();
    }

}
