package com.wed.controller;

import com.wed.model.Book;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.GetMapping;


import java.util.List;

@Controller
@RequestMapping
public class BookController {

    private final List<Book> books = List.of(
            new Book(1, "Clean Code", "Robert C. Martin", 39.99),
            new Book(2, "Effective Java", "Joshua Bloch", 45.50),
            new Book(3, "Spring in Action", "Craig Walls", 42.00),
            new Book(4, "Head First Design Patterns", "Eric Freeman", 37.75)
    );

    @GetMapping("/")
    public String home() {
        return "redirect:/books";
    }

    @GetMapping("/books")
    public String listBooks(Model model) {
        model.addAttribute("books", books); return "books/list";
    }

    @GetMapping("/books/{id}")
    public String bookDetail(@PathVariable("id") int id, Model model) {
        Book selectedBook = books.stream().filter(book -> book.getId() == id)
                .findFirst()
                .orElse(null);
        model.addAttribute("book", selectedBook); return "books/detail";
    }
}
