package org.books;

import java.io.Serializable;


import java.time.LocalDate;
import java.util.Objects;

public class Book implements Serializable
{
	private String title;
	private String author;
	private double price;
	private Category category;
	private LocalDate publishDate;
	
	//Parameterized Constructor
	public Book(String title, String author, double price, Category category, LocalDate publishDate) {
		super();
		this.title = title;
		this.author = author;
		this.price = price;
		this.category = category;
		this.publishDate = publishDate;
	}

	//Getter Methods
	public String getTitle() {
		return title;
	}

	public String getAuthor() {
		return author;
	}

	public double getPrice() {
		return price;
	}

	public Category getCategory() {
		return category;
	}

	public LocalDate getPublishDate() {
		return publishDate;
	}

	//Setter Methods
	public void setTitle(String title) {
		this.title = title;
	}

	public void setAuthor(String author) {
		this.author = author;
	}

	public void setPrice(double price) {
		this.price = price;
	}

	public void setCategory(Category category) {
		this.category = category;
	}

	public void setPublishDate(LocalDate publishDate) {
		this.publishDate = publishDate;
	}

	@Override
	public String toString() {
		return "Book [title=" + title + ", author=" + author + ", price=" + price + ", category=" + category
				+ ", publishDate=" + publishDate + "]";
	}

	@Override
	public int hashCode() {
		return Objects.hash(title);
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		Book other = (Book) obj;
		return Objects.equals(title, other.title);
	}

	
	
	
}
