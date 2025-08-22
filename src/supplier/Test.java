package supplier;

import java.util.Random;
import java.util.function.Supplier;

public class Test {

	
	public static void main(String[] args) {
		
//		same sequence every time
//		deterministic
		Random random= new Random(314L);
		
//		you can use any long value as seed
//		571 -> 571L by complier -> implicit conversion
		Random random2= new Random(571);

		
//		omit the seed
//		different sequence each time
//		Random random= new Random();
		
		
//		generate a random integer b/w 0 to 9
		Supplier<Integer> newRandom= () -> random.nextInt(10);
		for(int i=0; i<5; i++) {
			
			System.out.println(newRandom.get());
		}
	}
}
