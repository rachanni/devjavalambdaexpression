package comparator;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;

import methodreference.unboundmethodref.User;

public class SortUserAsPerName {

	
	public static void main(String[] args) {
		
//		Create use
		
		User user1= new User("Ravi");
		User user2= new User("Aditya");
		User user3= new User("Shyam");
		User user4= new User("Durga");
		
		
		List<User> users= Arrays.asList(user1, user2, user3, user4);
		System.out.println("Before sorting: "+users);
		
		Comparator<User> byName= Comparator.comparing(user -> user.getName());
		users.sort(byName);
		System.out.println("After sorting: "+users);
		
//		users.stream().forEach(user -> System.out.println(user.getName()));
	}
}
