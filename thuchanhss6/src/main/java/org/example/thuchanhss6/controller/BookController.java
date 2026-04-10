package org.example.thuchanhss6.controller;

import org.example.thuchanhss6.model.Book;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

@Controller
public class BookController {
    List<Book> books = new ArrayList<>(
            Arrays.asList(
                    new Book(1, "Book 1", "Author 1", 10.0),
                    new Book(2, "Book 2", "Author 2", 20.0),
                    new Book(3, "Book 3", "Author 3", 30.0),
                    new Book(4, "Book 4", "Author 4", 40.0)
            )
    );
    @GetMapping
    public String getBooks(Model model) {
        model.addAttribute("books", books);
        return "book-list";
    }
    @GetMapping("/books/{id}")
    public String getBookById(@PathVariable int id, Model model) {
        Book book = books.stream().filter(b -> b.getId() == id).findFirst().orElse(null);
        model.addAttribute("book", book);
        return "book-detail";
    }

}
