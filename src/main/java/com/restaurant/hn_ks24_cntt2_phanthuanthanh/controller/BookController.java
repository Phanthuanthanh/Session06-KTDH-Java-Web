package com.restaurant.hn_ks24_cntt2_phanthuanthanh.controller;

import com.restaurant.hn_ks24_cntt2_phanthuanthanh.model.Book;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@Controller
public class BookController {

    private List<Book> books = new ArrayList<>();

    // Khởi tạo dữ liệu mẫu
    public BookController() {
        books.add(new Book(1, "Clean Code", "Robert C. Martin", 350000));
        books.add(new Book(2, "Spring in Action", "Craig Walls", 420000));
        books.add(new Book(3, "Effective Java", "Joshua Bloch", 280000));
        books.add(new Book(4, "Design Patterns", "GoF", 500000));
    }

    // Trang danh sách sách
    @GetMapping("/books")
    public String showBooks(Model model) {

        model.addAttribute("books", books);
        model.addAttribute("title", "Danh sách sách");

        return "books";
    }

    // Trang chi tiết sách
    @GetMapping("/books/{id}")
    public String showBookDetail(@PathVariable("id") int id, Model model) {

        Book foundBook = null;

        for (Book book : books) {
            if (book.getId() == id) {
                foundBook = book;
                break;
            }
        }

        // Nếu không tìm thấy book → quay về danh sách (tránh lỗi 500)
        if (foundBook == null) {
            return "redirect:/books";
        }

        model.addAttribute("book", foundBook);
        model.addAttribute("title", "Chi tiết sách");

        return "book-detail";
    }
}