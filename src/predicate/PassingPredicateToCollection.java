package predicate;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Predicate;

public class PassingPredicateToCollection {

	
	public static void main(String[] args) {
		
//		You are list of strings, remove the even length strings.
		List<String> immutableString = List.of("one", "two", "three", "four", "five");
		
		List<String> strings= new ArrayList<>(immutableString);
		Predicate<String> isEvenLength= s -> s.length()%2==0;
		strings.removeIf(isEvenLength);
		
//		java.lang.UnsupportedOperationException
//		immutableString.removeIf(isEvenLength);
		System.out.println("strings= "+strings);
	}
}
