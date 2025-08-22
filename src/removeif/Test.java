package removeif;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Predicate;

public class Test {

	public static void main(String[] args) {
		
		List<String> immutableStrings= List.of("one", "two", "three", "four", "five");
		List<String> strings= new ArrayList<String>(immutableStrings);
		Predicate<String> isEvenLength= s -> s.length()%2==0;
//		what if we call removeIf(Predicate p) on an immutable collection
		
//		java.lang.UnsupportedOperationException
//		immutableStrings.removeIf(isEvenLength); 
		
		strings.removeIf(isEvenLength);
		System.out.println("strings= "+strings);
	}
	
}
