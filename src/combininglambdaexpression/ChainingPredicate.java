package combininglambdaexpression;

import java.util.Arrays;
import java.util.List;
import java.util.function.Predicate;

//chaining predicate with default method

//suppose you need to process a list of strings, to keep only the strings that are
//non-null, non-empty, and shorter than 5 characters.


public class ChainingPredicate {

	public static void main(String[] args) {
		
		
		List<String> list= Arrays.asList(null, "", "abc", "abcd", "hello", "java", "lambdaexp", "a");
		
//		Approach 1 - Combine all the condition in a single predicate
		
		Predicate<String> p = s -> (s != null) && !s.isEmpty() && s.length() < 5;
		
//		Approach 2 - Write three predicate for three condition and chain then using default method
		
		Predicate<String> nonNull= s -> s!= null;
		Predicate<String> nonEmpty = s -> !s.isEmpty();
		Predicate<String> shorterThan5 = s -> s.length() < 5;
		
//		now chain than them
		Predicate<String> requiredPredicate = nonNull.and(shorterThan5).and(nonEmpty);
		
//		Testing our predicate
		list.stream().filter(requiredPredicate).forEach(s -> System.out.println(s));
		
		System.out.println("----------------------");
		
		list.stream().filter(p).forEach(s -> System.out.println(s));
		
		
		System.out.println("----------------------");
		
//		Approach 3 - One more way to do chaining
		
//		Using or()
		Predicate<String> isNull= s -> s == null;
		
		Predicate<String> isEmpty = s -> s.isEmpty();
		
		Predicate<String> isNullOrEmpty= isNull.or(isEmpty);
		
		Predicate<String> isNotNullNorEmpty= isNullOrEmpty.negate();
		
		Predicate<String> shorterThanFive= s -> s.length()<5;
		
		Predicate<String> requiredPredicateChain = isNotNullNorEmpty.and(shorterThanFive);
		
		list.stream().filter(requiredPredicateChain).forEach( s -> System.out.println(s));
		
		
	}
}
