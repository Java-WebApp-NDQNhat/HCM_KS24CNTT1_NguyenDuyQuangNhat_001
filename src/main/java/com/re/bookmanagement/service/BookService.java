package com.re.bookmanagement.service;

import com.re.bookmanagement.model.Book;
import com.re.bookmanagement.repository.BookRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class BookService {
    private final BookRepository repository;

    @Autowired
    public BookService(BookRepository repository) {
        this.repository = repository;
    }

    public List<Book> getAll() {
        return repository.getBooks();
    }

    public List<Book> filteredBook(String keyword) {
        return repository.filteredBook(keyword);
    }

    public Book findById(long id) {
        return repository.findById(id);
    }

    public void saveToRepo(Book book) {
        repository.saveToRepo(book);
    }

    public void delete(long id) {
        repository.delete(id);
    }
}
