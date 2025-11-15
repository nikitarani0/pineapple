package org.shoe;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Scanner;
import java.util.Set;
import java.util.stream.Stream;


public class Entry {

	public static void main(String[] args)
	{
		Scanner sc = new Scanner(System.in);
		boolean exit=false;
		
		Map<Integer, Shoe> shoeMap=new HashMap<>();
		
		while(!exit)
		{
		System.out.println("MENU:\n1. Add a new shoe\n2. Display all shoes\n3. All shoes sorted by Shoe ID\n4. Search most expensive shoe\n5. Remove shoes that are not available in the gallery\n6. Update shoe price based on brand\n7. Sort Shoe data as per price in descending order\n8. Save to file\n9. Load from file\n10. EXIT");
		System.out.println("Enter a choice: ");
		
		switch(sc.nextInt())
		{
		//add object
		case 1:
		{
			try {
				System.out.println("Enter shoe name:");
		        String name = sc.next();
		        
		        System.out.println("Enter brand name:");
		        String brand = sc.next();
		        
		        System.out.println("Enter scale:");
		        int scale = sc.nextInt();
		        
		        System.out.println("Enter price: ");
		        double price = sc.nextDouble();
		        
		        System.out.println("Is the shoe available?\n1.Yes\n2.No");
		        boolean available = sc.nextInt() == 1;
		        
		        System.out.println("Enter shoe type(FORMAL, CASUAL, SPORTS):");
		        String enteredType = sc.next().toUpperCase();
		        ShoeType shoeType = ShoeType.valueOf(enteredType);
		        
		        // create shoe using parameterized constructor
		        Shoe objShoe = new Shoe(name, brand, scale, price, available, shoeType);
		        shoeMap.put(objShoe.getShoeId(), objShoe);
		        
		        System.out.println("Shoe added successfully");
		    }catch(ShoeException e)
			{
				System.out.println("Error adding shoe"+e.getMessage());
			}
		}
		break;
		
		//display all
		case 2:
		{
			if(shoeMap.isEmpty())
				System.out.println("No shoes to display");
			else
			for(Shoe shoe:shoeMap.values())
				System.out.println(shoe);
			
		}
		break;
		
		//sort by shoeId
		case 3:
		{
			if(shoeMap.isEmpty())
				System.out.println("No shoes to display");
			else
			{
				//USING STREAMS
//				Set<Map.Entry<Integer, Shoe>> entrySet=shoeMap.entrySet();
//				Stream<Map.Entry<Integer, Shoe>> entryStream=entrySet.stream();
//				Stream<Map.Entry<Integer, Shoe>>  sortedStream=entryStream.sorted(Map.Entry.comparingByKey());
//				
//				for (Map.Entry<Integer, Shoe> entry : sortedStream.toList()) {
//				    System.out.println(entry.getValue());
//				}
				
				
				//USING COMPARABLE
				List<Shoe> shoes=new ArrayList<>(shoeMap.values());
				Collections.sort(shoes);
				
				for(Shoe shoe:shoes)
				{
					System.out.println(shoe);
				}
			}
		}
		break;
		
		//search most expensive shoe
		case 4:
		{
			Shoe maxShoe=null;
			if(shoeMap.isEmpty())
				System.out.println("No shoes to display");
			else
			{
			double maxPrice=0;
			for(Shoe shoe:shoeMap.values())
			{
				if(shoe.getPrice()>maxPrice)
				{
					maxPrice=shoe.getPrice();
					maxShoe=shoe;
				}
			}
			}
			System.out.println("Most Expensive shoe is: "+ maxShoe);
		}
		break;
		
		//Remove shoes that are not available in the gallery
		case 5:
		{
			Iterator<Shoe> itr=shoeMap.values().iterator();
			while(itr.hasNext())
			{
				Shoe shoe=itr.next();
				if(!shoe.isAvailableInGallery()) 
				{
					itr.remove();
				}
			}
			System.out.println("Unavailable shoes removed successfully");
			
		}
		break;
		
		//Update shoe price based on brand
		case 6:
		{
			System.out.println("Enter a brand whose price needs to be updated: ");
			String brandUpdate=sc.next();
			for(Shoe shoe:shoeMap.values())
			{
				if(shoe.getBrand().equalsIgnoreCase(brandUpdate))
				{
					shoe.setPrice(shoe.getPrice()+100);
				}
			}
			
			System.out.println("Price for shoes of brand "+brandUpdate+" has been updated" );
			
		}
		break;
		
		//Sort Shoe data as per price in descending order
		case 7:
		{
			if(shoeMap.isEmpty())
				System.out.println("No shoes to display");
			else
			{
				List<Shoe> shoeList= new ArrayList<>(shoeMap.values());
				
				Collections.sort(shoeList, (s1, s2)-> Double.compare(s2.getPrice(),s1.getPrice()));
				
				System.out.println();
				for(Shoe shoe: shoeList)
				{
					System.out.println(shoe);
				}	
			}

		}
		break;
		
		//SAVE
		case 8:
		{
			try(ObjectOutputStream o = new ObjectOutputStream(new FileOutputStream("Shoe.txt")))
			{
				o.writeObject(shoeMap);
				System.out.println("File created and data saved successfully");
				
				
			} catch (FileNotFoundException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			} catch (IOException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		}
		break;
		
		//LOAD
		case 9:
		{
			try(ObjectInputStream o = new ObjectInputStream(new FileInputStream("Shoe.txt")))
			{
				shoeMap=(Map<Integer, Shoe>)o.readObject();
				System.out.println("Data loaded successfully");
				
				
			} catch (FileNotFoundException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			} catch (IOException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			} catch (ClassNotFoundException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		}
		break;
		
		case 10:
		{
			exit=true;
		}
		break;
		}
		}
	}

}
