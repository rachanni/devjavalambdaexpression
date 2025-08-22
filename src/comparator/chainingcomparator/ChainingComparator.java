package comparator.chainingcomparator;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;

import methodreference.unboundmethodref.User;

public class ChainingComparator {

	public static void main(String[] args) {
		
//		The company you are working for is currently very happy with the Comparable<User>
//		you have delivered. But there is a new requirement in version 2 : the User class now has 
//		a firstName and lastName, and you need to produce a new Comparator to handle this change.
		
		Comparator<User> byFirstName= Comparator.comparing(user -> user.getFirstName());
		
		Comparator<User> byLastName= Comparator.comparing(user -> user.getLastName());
		
		Comparator<User> byFirstNameThenLastName= byFirstName.thenComparing(byLastName);
		
		 List<User> users = Arrays.asList(
		            new User("Ravi", "Kumar"),
		            new User("Aditya", "Singh"),
		            new User("Ravi", "Verma"),
		            new User("Shyam", "Yadav"),
		            new User("Aditya", "Mishra"),
		            new User("Ravi", "Agarwal")
		        );
		
		 System.out.println("Before sorting: "+users);
		 users.sort(byFirstNameThenLastName);
		 System.out.println("After sorting: "+users);
		 
	}
	
}
