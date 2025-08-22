package supplier;

import java.util.Random;
import java.util.function.IntSupplier;

public class OptimalCodeToSupplyInteger {

	public static void main(String[] args) {
		
		Random random = new Random(314L);
		
//		here no need to mention return type
		IntSupplier newRandom = () -> random.nextInt(10);
		
		for(int i=0; i< 5; i++) {
			System.out.println(newRandom.getAsInt());
		}
	}
}
