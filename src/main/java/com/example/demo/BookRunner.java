package com.example.demo;

import com.example.demo.entity.Book;
import com.example.demo.repository.BookRepository;

import org.springframework.boot.CommandLineRunner;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Component;

@Component
public class BookRunner implements CommandLineRunner {

    private final BookRepository bookRepository;

    public BookRunner(BookRepository bookRepository) {
        this.bookRepository = bookRepository;
    }

    @Override
    public void run(String... args) {
        bookRepository.save(new Book("Spring in Action", "Craig Walls", true, 39.99));
        bookRepository.save(new Book("Hibernate Tips", "Thorben Janssen", true, 29.99));
        bookRepository.save(new Book("Java Concurrency", "Brian Goetz", true, 49.99));
        bookRepository.save(new Book("Draft Notes", "Unknown Author", false, 9.99));

        System.out.println("Affordable published books:");
        bookRepository.findAffordablePublishedBooks(40.00)
                .forEach(book -> System.out.println(book.getTitle() + " - " + book.getPrice()));

        System.out.println("\nPaged books by author containing 'a':");
        Page<Book> page = bookRepository.findByAuthorContainingIgnoreCase(
                "a",
                PageRequest.of(0, 2, Sort.by("price").ascending())
        );

        page.forEach(book -> System.out.println(book.getTitle()));
        System.out.println("Total elements: " + page.getTotalElements());
        System.out.println("Total pages: " + page.getTotalPages());
    }
}