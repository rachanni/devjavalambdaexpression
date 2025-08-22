package consumer.defaultmethod;

import java.util.function.Consumer;
import java.util.logging.Logger;

public class ChainingConsumerWithDefaultMethod {

	
	public static void main(String[] args) {
		
		Logger logger= Logger.getLogger("MyApplicationLogger");
		Consumer<String> log= message -> logger.info(message);
		Consumer<String> print= message -> System.out.println(message);
		Consumer<String> logAndPrint= log.andThen(print);
		
	}
}
