package comparator.handlingnullvalue;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;

public class StringSorting {

	
	public static void main(String[] args) {
		
//		Write null safe comparator to compare list of string object
		Comparator<String> naturalOrder= Comparator.naturalOrder();
		
		Comparator<String> naturalNullLast= Comparator.nullsLast(naturalOrder);
		
		List<String> strings= Arrays.asList("one", null, "two", "three", null, null, null, "four", "five");
		strings.sort(naturalNullLast);
		System.out.println(strings);
	}
}
