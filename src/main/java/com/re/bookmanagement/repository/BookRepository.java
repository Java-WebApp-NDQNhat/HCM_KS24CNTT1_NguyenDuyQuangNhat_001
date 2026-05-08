package com.re.bookmanagement.repository;

import com.re.bookmanagement.model.Book;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;

@Repository
public class BookRepository {
    private final List<Book> books;
    private long id = 0;

    public BookRepository() {
        books = new ArrayList<>();
    }

    public boolean isIdExisted(long id) {
        Book tmp = books.stream().filter(b -> b.getId() == id).findFirst().orElse(null);
        return tmp != null;
    }

    public List<Book> getBooks() {
        return books;
    }

    public List<Book> filteredBook(String keyword) {
        if (keyword == null || keyword.trim().isEmpty()) {
            return books;
        }

        String lower = keyword.trim().toLowerCase();
        return books.stream()
                .filter(b -> b.getTitle().toLowerCase().contains(lower)
                        || b.getAuthor().toLowerCase().contains(lower))
                .toList();
    }

    public Book findById(long id) {
        return books.stream().filter(b -> b.getId() == id).findFirst().orElse(null);
    }

    public void saveToRepo(Book book) {
        if (book.getId() == 0) {
            book.setId(++id);
            books.add(book);
            return;
        }

        for (int i=0; i< books.size(); i++) {
            if (book.getId() == books.get(i).getId()) {
                books.set(i, book);
                return;
            }
        }

        books.add(book);
    }

    public void delete(long id) {
        books.removeIf(book -> book.getId() == id);
    }
}
