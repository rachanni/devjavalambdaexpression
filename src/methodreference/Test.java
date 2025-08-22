package methodreference;

import java.util.function.Consumer;

public class Test {

	public static void main(String[] args) {
		
		
//		Consumer<String> printer = s -> System.out.println(s);
		
//		It can be easily written using method reference
		Consumer<String> printer = System.out::println;
		printer.accept("ravi");
		
	}
}
