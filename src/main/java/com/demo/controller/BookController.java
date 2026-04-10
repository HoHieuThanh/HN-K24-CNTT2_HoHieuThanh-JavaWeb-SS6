package com.demo.controller;

import com.demo.model.Book;
import com.demo.service.BookService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@Controller("/")
public class BookController {
    private BookService service;
    @Autowired
    public BookController(BookService service) {
        this.service = service;
    }
    @GetMapping("/books")
    public String getBooks(Model model) {
        model.addAttribute("books", service.getAllBooks());
        return "book-list";
    }
    @GetMapping("/books/{id}")
    public String getBookDetail(@PathVariable("id") int id, Model model) {
        Book book = service.findById(id);
        if (book == null) {
            model.addAttribute("error", "Không tìm thấy món ăn!");
            return "redirect:/books";
        }
        model.addAttribute("book", book);
        return "book-detail";
    }
}
