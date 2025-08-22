package consumer;

import java.util.function.Consumer;

public class ConsumingStringObject {

	public static void main(String[] args) {
		
		Consumer<String> printer= s -> System.out.println(s);
		printer.accept("ravi");
	}
}
