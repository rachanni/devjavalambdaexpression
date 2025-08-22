package comparator;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.function.Function;

public class Test {

	
	public static void main(String[] args) {
		
//		natural order comparator
		Comparator<Integer> comparatorNaturalOrder= (i1, i2) -> Integer.compare(i1, i2);
		
		System.out.println(comparatorNaturalOrder.compare(5, 10));
		System.out.println(comparatorNaturalOrder.compare(20, 10));
		System.out.println(comparatorNaturalOrder.compare(10, 10));
		
		
//		using it in sorting
		
		List<Integer> list= Arrays.asList(15,25,10,9,78,76);
		list.sort(comparatorNaturalOrder);
		System.out.println(list);
		
//		Write a comparator to compare strings in a non-natural way.
		
		Comparator<String> comparatorString= (s1, s2) -> Integer.compare(s1.length(), s2.length());
		
		List<String> strings= Arrays.asList("cat", "house", "elephant");
		strings.sort(comparatorString);
		System.out.println(strings);
		
//		Another way to write 
		
//		return string length
		Function<String, Integer> stringLength= s -> s.length();
		Comparator<String> compareStringBasedOnLength= (s1, s2) -> Integer.compare(stringLength.apply(s1), stringLength.apply(s2));
		strings.sort(compareStringBasedOnLength);
		System.out.println(strings);
		
//		Use factory method comparing() -> Argument is Function
		Comparator<String> comparatorStringUsingFactoryMethod= Comparator.comparing(s -> s.length());
		strings.sort(comparatorStringUsingFactoryMethod);
		System.out.println(strings);
	}
}
