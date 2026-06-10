package sys.main;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;

import sys.bean.Company;
import sys.bean.Course;

public class Main {

	public static void main(String[] args) {
		
		// alternativa 1
		int arrayInt [] = new int [3];
		arrayInt[0]=26;
		arrayInt[1]=28;
		arrayInt[2]=40;
		
		for(int i=0; i< arrayInt.length; i++) {
			
			System.out.println("arrayInt " + arrayInt[i]);
		}
		
		
		// alternativa 2 --->>> più efficiente della 1
		boolean arrayBool [] = {true,true,false};
		
        for(int i=0; i< arrayBool.length; i++) {
			
			System.out.println("arrayBool " + arrayBool[i]);
		}
        
        
        Course coursesArray [] = new Course[3];
        coursesArray[0]= new Course("0001","Java SE","Rome");
        coursesArray[1]= new Course("0002","Angular","Milan");
        coursesArray[2]= new Course("0003","React","Florence");
        
        // for enhanced
        for (Course course : coursesArray) {
        	
        	System.out.println("coursesArray " + course.toString());
        	
        }
        
        
        Object array [] = new Object[2];
        array[0] = new Course("0004","Spring","Neaples");
        array[1] = new Company("123","company","Rome");
        
        for (Object object : array) {
        	
        	System.out.println("array " + object.toString());
        	
        }
        
        
        /*
         * Viene considerata una best practice quando si lavora
         * con struttura dat dinamiche utilizzare un costrutto java
         * chiamato Generics (introdotto da Java 5) che consente
         * di tipizzare esplicitamente la struttura dati
         */
        
       // esempio di ArrayList omogenea
        ArrayList<Course> coursesList = new ArrayList<>();
        Course course1 = new Course("0005","SQL","Rome");
        Course course2 = new Course("0006","Spark","Milan");
        coursesList.add(course1); //--->>> locazione con indice 0
        coursesList.add(course2); //---->>> locazione con indice 1
       
        
        // forEach
        coursesList.forEach((course) -> 
        System.out.println("coursesList " + course.toString()));
        
        // Esempio di ArrayList etereogenea
        ArrayList<Object> list = new ArrayList<>();
        Course course3 = new Course("0007","Apache","Rome");
        Company company1 = new Company("345","company2","Milan");
        list.add(course3);
        list.add(company1);
        
        list.forEach((element) -> 
        System.out.println("list " + element.toString()));
        
        
        ArrayList<String> daysList = new ArrayList<>();
        daysList.add("lunedi");
        daysList.add("martedi");
        daysList.add("mercoledi");
        daysList.add("giovedi");
        daysList.add("venerdi");
        daysList.add("sabato");
        daysList.add("domenica");
        daysList.add("lunedi");
        
        daysList.forEach((day) -> System.out.println("daysList " + day));
        
        //Autoboxing
		ArrayList<Integer> numbers = new ArrayList<>();
		numbers.add(7);
		numbers.add(19);
		numbers.add(11);
		
		numbers.forEach((number)-> System.out.println("numbers " + number));
		
		
		HashSet<String> daysSet = new HashSet();
		daysSet.add("lunedi");
		daysSet.add("martedi");
		daysSet.add("mercoledi");
		daysSet.add("giovedi");
		daysSet.add("venerdi");
		daysSet.add("sabato");
		daysSet.add("domenica");
		daysSet.add("lunedi");
		
		daysSet.forEach((day)-> System.out.println("daysSet " + day));
		
		
		HashSet<Course> coursesSet = new HashSet<>();
		Course course4 = new Course("0007","Apache","Rome");
		coursesSet.add(course1);
		coursesSet.add(course2);
		coursesSet.add(course3);
		coursesSet.add(course4);
		
		coursesSet.forEach((course)-> 
		System.out.println("coursesSet " + course.toString()));
		
		HashMap<String,Course> coursesMap = new HashMap<>();
		coursesMap.put("key1",course1);
		coursesMap.put("key2",course1);
		// ANTI PATTERN stessa chiave
		coursesMap.put("key2", course2);
		
		coursesMap.forEach((key,value)-> 
		System.out.println("coursesMap " + key + " " +  value));
		
		
		
		String [] messages = {"hello","by","goodby"};
		// sort -->>> ordina in modalità ASC
		Arrays.sort(messages);
	    for (String message : messages) {
	    	
	    	System.out.println(message);
	    }
	    
	    // sort e il reversOrder si ottiene modalità discendente
	    Arrays.sort(messages,Collections.reverseOrder());
        for (String message : messages) {
	    	
	    	System.out.println(message);
	    }
        
        
        List<String> booksList = new ArrayList<>();
		booksList.add("Spring AI");
		booksList.add("Angular in action");
		
		// sort su collection ordina in modalità ascendente per collection in generale
		Collections.sort(booksList);
		
		booksList.forEach((book)-> System.out.println("booksList " + book));
		
		
		Collections.sort(booksList,Collections.reverseOrder());
		
		// sort su collection insieme  al reverseOrder ordina in modalità discendente per collection in generale
		booksList.forEach((book)-> System.out.println("booksList " + book));
		
		
		
		
	}

}
