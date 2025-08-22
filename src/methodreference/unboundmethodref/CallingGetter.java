package methodreference.unboundmethodref;

import java.util.function.Function;

public class CallingGetter {

	
	public static void main(String[] args) {
		
		User user1 = new User("Ravi");
		User user2 = new User("Ramesh");
		
		Function<User, String> getName= user -> user.getName();
		System.out.println(getName.apply(user1));
		
//		using unbound method reference
		Function<User, String> getNameUsingMethodRef= User :: getName;
		System.out.println(getNameUsingMethodRef.apply(user2));
	}
}
