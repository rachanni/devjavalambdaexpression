package comparator.chainingcomparator;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;

public class Test {

	
	public static void main(String[] args) {
		
//		compare string as per length and then with their natural order
		
//		Comparator<String> byLengthThenAlphabetically= 
//				Comparator.comparing(s -> s.length())
//				          .thenComparing(Comparator.naturalOrder());    
		
		
		Comparator<String> byLengthThenAlphabetically= 
				Comparator.comparingInt((String s )-> s.length())
				          .thenComparing(Comparator.naturalOrder()); 
				
		
		List<String> strings= Arrays.asList("one", "two", "three", "four", "five");
		strings.sort(byLengthThenAlphabetically);
		System.out.println(strings);
		
//		if you need to sort previous list in reverse order, you can use the
//		nice reversed() method from the Comparator interface
		
		strings.sort(byLengthThenAlphabetically.reversed());
		System.out.println(strings);
	}
}
