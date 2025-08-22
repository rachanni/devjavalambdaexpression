package consumer;

import java.util.List;
import java.util.function.Consumer;

public class PassingConsumerToIterable {

	
	public static void main(String[] args) {
		
		List<String> strings= List.of("Apple", "Tiger", "Lion");
		Consumer<String> printer= s -> System.out.println(s);
		
//		passing consumer to forEach()
		strings.forEach(printer);
	}
}
