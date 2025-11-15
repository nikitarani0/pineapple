package org.bookutils;

import java.time.LocalDate;

import java.util.HashMap;
import java.util.Map;

import org.books.Book;
import org.books.Category;

public class CollectionUtils {

	public static Map<String , Book> populateBookShop()
	{
		
		Map<String, Book> books=new HashMap<>();
		books.put("The Kite Runner", new Book("The Kite Runner","Khaled Hosseini", 500, Category.FICTION, LocalDate.of(2003, 7, 8)));
		books.put("The Alchemist", new Book("The Alchemist","Paolo Cohello", 500, Category.FICTION, LocalDate.of(2003, 7, 8)));
		books.put("A brief History of Time", new Book("A brief History of Time","Stephen Hawking",400,Category.SCIENCE, LocalDate.of(2000, 4,5)));
		books.put("Clean Code", new Book("Clean Code", "Robert C. Martin", 900, Category.TECHNOLOGY, LocalDate.of(2008, 8, 11)));
		books.put("Sapiens", new Book("Sapiens", "Yuval Noah Harari", 600, Category.HISTORY, LocalDate.of(2011, 6, 4)));
		return books;
		
	}

}
