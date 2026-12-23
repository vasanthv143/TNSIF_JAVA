package org.tnsif.cg.c2tc.collections;

//import java.util.List;
//import java.util.ArrayList;
//import java.util.Collections;
//import java.util.List;
import java.util.*;

public class ArrayListDemo {

	public static void main(String[] args) {
		List<String> students = new ArrayList<>();
		students.add("ravi");
		students.add("Priya");
		students.add("Mohan");
		students.add("Tejas");
		students.add(1,"Anitha");
		System.out.println("List"+students);
		System.out.println("Index 2"+students.get(2));
		students.set(2, "pavan");
		students.remove("Tejas");
		System.out.println("Update List"+students);
		System.out.println("Has Anithat"+students.contains("Anitha"));
		System.out.println("Size"+students.size());
		Collections.sort(students);
		System.out.println("Sorted List"+students);
		

	}

}


