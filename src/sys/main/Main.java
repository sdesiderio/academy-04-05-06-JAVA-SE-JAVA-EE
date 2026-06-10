package sys.main;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Stream;

import sys.bean.Tutorial;

public class Main {

	public static void main(String[] args) {
		
		// INIZIALIZZAZIONE DI UNO STREAM DA SCRATCH
		Stream<String> days = Stream.of("lunedi","martedi","mercoledi","giovedi",
				                        "venerdi","sabato","domenica","lunedi");
		
		days.forEach((day)-> System.out.println("days " + day));
		
		// INIZIALIZZAZIONE DI UNO STREAM DA SCRATCH
		Stream<String> colors = Stream.of("red","green","blue","orange","blue");
		
		// distinct = operatore che elimina i duplicati
		colors.distinct().forEach((color)-> System.out.println("colors " + color));
		
	    // INIZIALIZZAZIONE DI UNO STREAM DA SCRATCH
		Stream<String> letters = Stream.of("a","z","h","b","f");
		
		// sorted = oeratore di ordinamento con ordine crescente
		letters.sorted().forEach((letter)-> System.out.println("letters " + letter));
		
		
		Stream<Integer> numbers = Stream.of(2,7,9,23,45,9);
		
		numbers.distinct().filter((number)-> number.equals(7)).
		forEach((number) -> System.out.println("numbers " + number));
		
		
		Stream<Integer> numbersNew = Stream.of(2,7,9,23,45,9);
		
		numbersNew.map((number)-> number * 2).
		forEach((number) -> System.out.println("numbers " + number));
		
		
		Stream<Integer> numbersNew1 = Stream.of(8,9,11);
		System.out.println(numbersNew1.reduce((0),(a,b)-> (a+b)));
		
		
		Tutorial t1 = new Tutorial("abc","Java");
		Tutorial t2 = new Tutorial("def","Angular");
		Tutorial t3 = new Tutorial("abc","Java");
		Stream<Tutorial> tutorials = Stream.of(t1,t2,t3);
		tutorials.distinct().forEach((tutorial)-> System.out.println("tutorials " + tutorial));
		
		// il metodo toList converte uno Stream in una List
		Stream<String> courses = Stream.of("React","SQL","Spring");
		courses.toList().
		forEach((course)-> System.out.println("courses " + course));
		
		// il metodo toArray converte uno Stream in un array di Object
		Stream<Integer> numbersNew2 = Stream.of(10,20,30);
		Object [] array = numbersNew2.toArray();
		
		for (Object object : array) {
			
			System.out.println("numbersNew2 " + object);
		}
		
		List<String> coursesList = new ArrayList<>();
		coursesList.add("React");
		coursesList.add("Javascript");
		// il metodo stream applicato ad una collection converte la collection in uno Stream
		Stream<String> coursesStream = coursesList.stream();
		coursesStream.forEach((course)-> System.out.println("coursesStream " + course));
		
		
		String books [] = {"book1","book2","book3"};
		// il metod stram dell'API Arrays consente di convertire un array in uno stream, passando in input l'array
		Arrays.stream(books).forEach((book)-> System.out.println(book));
		

	}

}
