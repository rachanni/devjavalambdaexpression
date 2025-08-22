package methodreference.ctormethodreference;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Function;
import java.util.function.Supplier;

public class Test {

	public static void main(String[] args) {
		
		Supplier<List<String>> list = () -> new ArrayList<>();
		
//		Using ctor method reference
		Supplier<List<String>> listUsingCtorRef = ArrayList :: new;
		
//		Here i am using diamond operator
		Supplier<List<String>> listUsingRef = ArrayList<String> :: new;
		
//		we can also use Function to get List of specific size
		Function<Integer, List<String>> listUsing = size -> new ArrayList<>(size);
		
//		we can use ctor ref
		Function<Integer, List<String>> listUsingFunction= ArrayList :: new;
		
	}
}
