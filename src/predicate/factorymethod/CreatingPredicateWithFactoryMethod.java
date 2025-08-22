package predicate.factorymethod;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.function.Predicate;

public class CreatingPredicateWithFactoryMethod {

	
	public static void main(String[] args) {
		
//		creating Predicate with Factory method
		
		Predicate<String> isEqualToDuke= Predicate.isEqual("Duke");
		
//		Testing isEqualToDuke Predicate
		System.out.println(isEqualToDuke.test("Duke"));
		System.out.println(isEqualToDuke.test("DUKE"));
		System.out.println(isEqualToDuke.test("duke"));
		
//		Another factory method 
//		not() -> Since Java 11 
		
		Predicate<Collection<String>> isEmpty= collection -> collection.isEmpty();
		Predicate<Collection<String>> isNotEmpty= Predicate.not(isEmpty);
		
		Collection<String> list1= Arrays.asList("A");
		Collection<String> list2= Arrays.asList();
		Collection<String> list3= new ArrayList<String>();
		System.out.println("Testing not() factory method ");
		System.out.println(isNotEmpty.test(list1));
		System.out.println(isNotEmpty.test(list2));
		System.out.println(isNotEmpty.test(list3));
		
		
		
	}
}
