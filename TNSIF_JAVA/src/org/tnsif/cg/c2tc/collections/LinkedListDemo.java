package org.tnsif.cg.c2tc.collections;
import java.util.*;



public class LinkedListDemo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		LinkedList<String> history = new LinkedList<>(Arrays.asList("google.com", "youtube.com", "gmail.com"));
//		history.add("google.com");
//		history.add("youtyube.com");
		history.addFirst("home");
		history.addLast("gmail.com");
		
		System.out.println("List" + history);
		
		System.out.println("First" + history.getFirst());
		System.out.println("Last" + history.getLast());
		
		history.removeFirst();
		history.removeLast();
		System.out.println("After remove" + history);
		
		
		

	}

}
