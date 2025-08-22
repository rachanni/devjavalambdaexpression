package methodreference.staticmethodreference;

import java.util.function.IntBinaryOperator;

public class MaxUsingMethRef {

	
	public static void main(String[] args) {
		
		IntBinaryOperator max = (a, b) -> Integer.max(a, b);
		
//		using static method reference
		IntBinaryOperator maxUsingRef= Integer :: max;
		
		
		System.out.println(max.applyAsInt(35, 10));
		
		System.out.println(max.applyAsInt(14, 15));
	}
}
