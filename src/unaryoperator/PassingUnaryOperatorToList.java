package unaryoperator;

import java.util.Arrays;
import java.util.List;
import java.util.function.UnaryOperator;

public class PassingUnaryOperatorToList {

	
	public static void main(String[] args) {
		
//		Write a function to convert given list of string object to Uppercase
		List<String> strings= Arrays.asList("one", "two", "three");
//		why UnaryOperator ? 
//		b/c input type is String and o/p type is also String
		UnaryOperator<String> toUpperCase= word -> word.toUpperCase();
		strings.replaceAll(toUpperCase);
		System.out.println(strings);
	}
}
