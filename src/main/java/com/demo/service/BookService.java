package com.demo.service;

import com.demo.model.Book;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class BookService {
    public List<Book> getAllBooks() {
        List<Book> list = new ArrayList<>();
        list.add(new Book(1, "Tài liệu A", "Nguyễn Văn A", 100000));
        list.add(new Book(2, "Sách giáo khoa B", "NXB Kim B", 120000));
        list.add(new Book(3, "Lịch sử loài người", "NXB Vũ C", 400000));
        list.add(new Book(4, "Tài liệu D", "Nguyễn Văn D", 90000));
        return list;
    }
    public Book findById(int id){
        return getAllBooks().stream()
                .filter(b -> b.getId() == id)
                .findFirst()
                .orElse(null);
    }

}
