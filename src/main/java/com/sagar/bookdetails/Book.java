package com.sagar.bookdetails;

import java.util.Arrays;
import java.util.List;

import static java.util.Arrays.*;

record Book(String id, String name, int pageCount, String authorId) {

    private static List<Book> books = asList(
            new Book("book-1", "Harry Potter and the Philosopher's Stone", 223, "author-1"),
            new Book("book-2", "Moby Dick", 635, "author-2"),
            new Book("book-3", "Interview with the vampire", 371, "author-3")
    );

    public static Book getById(String id) {
        for (Book book : books) {
            if (book.id().equals(id)) {
                return book;
            }
        }
        return null;
    }

}