package com.librarymanagement;

import com.librarymanagement.model.Author;
import com.librarymanagement.model.Book;
import com.librarymanagement.service.Library;

public class Main {
    public static void main(String[] args) {
        // Создаем библиотеку
        Library library = new Library();
        
        // Создаем авторов
        Author tolkien = new Author("J.R.R. Tolkien");
        Author rowling = new Author("J.K. Rowling");
        
        // Добавляем книги в библиотеку
        library.addBook(new Book("The Hobbit", tolkien, 1937));
        library.addBook(new Book("The Lord of the Rings", tolkien, 1954));
        library.addBook(new Book("Harry Potter and the Philosopher's Stone", rowling, 1997));
        
        // Демонстрация поиска по автору
        System.out.println("Книги Толкина:");
        library.findBooksByAuthor("J.R.R. Tolkien").forEach(book -> 
            System.out.println(" - " + book.getTitle() + " (" + book.getYear() + ")")
        );
        
        // Демонстрация поиска по году
        System.out.println("\nКниги 1997 года:");
        library.findBooksByYear(1997).forEach(book -> 
            System.out.println(" - " + book.getTitle() + " by " + book.getAuthor().getName())
        );
    }
}
