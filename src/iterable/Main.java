package iterable;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Consumer;

public class Main{
	
	public static void main(String[] args) {
		
		List<String> strings= new ArrayList<>();
		strings.add("A");
		strings.add("B");
		strings.add("T");
		strings.add("L");
		
		Consumer<String> printer= s -> System.out.println(s);
		strings.forEach(printer);
		
		System.out.println("------------------");
		
//		we can directly write consumer
		strings.forEach(s -> System.out.println(s));
	}
}