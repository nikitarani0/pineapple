package org.tester;
import org.books.*;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Scanner;

import org.bookexception.*;
import org.bookutils.*;



public class BookShop {

	public BookShop() {
		// TODO Auto-generated constructor stub
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Map<String, Book> shop=CollectionUtils.populateBookShop();
		List<Book> cart = new ArrayList<>();
		Scanner sc= new Scanner(System.in);
		
		boolean exit=false;
		while(!exit)
		{
			System.out.println("MENU:\n1. Display Books from the shop\n2. Add Book to the cart\n3. Show Cart\n4. Checkout");
			
			switch(sc.nextInt())
			{
			case 1:
			{
				shop.values().forEach(System.out::println);
			}
			break;
			
			case 2:
			{
				System.out.println("Enter a book title to add in the cart: ");
				sc.nextLine();
				String title=sc.nextLine();
				try{
					Book b=shop.get(title);
				
				if(b!=null)
					cart.add(b);
				else
					throw new BookHandlingException("Book Not Found");
		
			} catch (BookHandlingException e)
			{
				System.out.println(e.getMessage());
			}
			}
			break;
			
			case 3:
			{
				System.out.println("Books in the cart are: ");
				for(Book book:cart)
				{
					System.out.println(book);
				}
			}
			break;
			
			case 4:
			{
				double total=0;
				for(Book book: cart)
				{
					total+=book.getPrice();	
				}
				
				System.out.println("Total: "+total);
				System.out.println("Books purchased: ");
				for(Book book:cart)
				{
					System.out.println(book.getTitle());
				}
				try {
					IOUtils.saveCart(cart, "cart.txt");
				} catch (IOException e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}
				System.out.println("Cart Saved Successfully");
				
				exit=true;
				
			}
			break;
			}
			
		}
		sc.close();
		
	}
}


