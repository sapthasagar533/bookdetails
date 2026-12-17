package com.sagar.bookdetails;
import java.util.Arrays;
import java.util.List;

import static java.util.Arrays.asList;

record Author(String id, String firstName, String lastName) {

    private static List<Author> authors = asList(
            new Author("author-1", "Joanne", "Rowling"),
            new Author("author-2", "Herman", "Melville"),
            new Author("author-3", "Anne", "Rice")
    );

    public static Author getById(String id) {
        for (Author author : authors) {
            if (author.id().equals(id)) {
                return author;
            }
        }
        return null;
    }

}
