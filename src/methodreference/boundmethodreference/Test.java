package methodreference.boundmethodreference;

import java.util.function.Consumer;

public class Test {

	public static void main(String[] args) {
		
		Consumer<String> printer = s -> System.out.println(s);
		
//		using bound method reference
		Consumer<String> printerUsingRef = System.out :: println;
		printer.accept("ravi");
		printerUsingRef.accept("ravi");
	}
}
