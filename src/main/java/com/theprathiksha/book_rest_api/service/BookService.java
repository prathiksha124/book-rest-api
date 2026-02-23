package com.theprathiksha.book_rest_api.service;

import com.theprathiksha.book_rest_api.entity.Book;
import org.springframework.stereotype.Service;

import java.util.List;
@Service
public interface BookService {
    List<Book> getAllBooks();
    Book getBookById(Integer id);
    Book addBook(Book book);
    Book updateBook(int id,Book book);
    void deleteBook(int id);


}
