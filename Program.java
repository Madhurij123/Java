package com.sunbeam;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.ListIterator;

public class Program {

	public static void main(String[] args) {
		List<Book> list = new ArrayList<>(); 
		Collections.addAll(list,
			new Book(4, "The Alchemist", "Novel", 493.23),
		    new Book(1, "The Archer", "Novel", 723.53),
		    new Book(5, "The Fountainhead", "Novel", 652.73),
		    new Book(2, "Atlas Shrugged", "Novel", 872.94),
		    new Book(6, "Harry Potter", "Novel", 423.68),
		    new Book(3, "Lord of Rings", "Novel", 621.53)	
		);
		System.out.println("Books : ");
		for(Book b : list) {
			System.out.println(b);
		}
		System.out.println();
		int index = 3; 
		Book bk = list.get(index); 
		System.out.println(bk.toString());
		System.out.println();
		//Bidirectional traversal using listIterator (REV) 
		
		System.out.println("FWD : ");
		
		ListIterator<Book> trav = list.listIterator();
		while(trav.hasNext()) {
			Book ele = trav.next(); 
			System.out.println(ele);
		}
		System.out.println();
		System.out.println("REV : ");
		trav = list.listIterator(list.size());
		while(trav.hasPrevious()) {
			Book ele = trav.previous(); 
			System.out.println(ele);
		}
		System.out.println();
		
		// searching -- find given element -- indexOf(), lastIndexOf(), contains(), remove(obj)
		//	to function these methods correctly, the element class (like Book) must have overridden equals() method
		//	and equals() should compare on desired fields (like id).
		int id = 5; 
		Book key = new Book(); 
		key.setId(id);
		
		int idx = list.indexOf(key); 
		if(idx!=-1) {
			Book b = list.get(idx); 
			System.out.println( b + " found ");
		}
		else 
			System.out.println("not found");
		System.out.println();
		
		Collections.sort(list);
		System.out.println("Books ID  : ");
		for(Book b : list) {
			System.out.println(b);
		}
		System.out.println();
		
		
		class BookNameComparator implements Comparator<Book>{

			@Override
			public int compare(Book x, Book y) {
				int diff = x.getName().compareTo(y.getName()); 
				return diff; 
			}
			
		}
		Collections.sort(list, new BookNameComparator());
		System.out.println("Books sorted on Name  : ");
		for(Book b : list) {
			System.out.println(b);
		}
		System.out.println();
		
		class BookPriceComparator implements Comparator<Book>{

			@Override
			public int compare(Book x, Book y) {
				int diff = Double.compare(x.getPrice(),y.getPrice()); 
				return diff; 
			}
			
		}
		list.sort(new BookPriceComparator());
		System.out.println("Books sorted on Price  : ");
		for(Book b : list) {
			System.out.println(b);
		}
	
	}

}
