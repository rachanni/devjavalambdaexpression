package methodreference.staticmethodreference;

import java.util.function.DoubleUnaryOperator;

public class SquareRoot {

	public static void main(String[] args) {
		
		
		DoubleUnaryOperator sqrt = a -> Math.sqrt(a);
		
//		Using static method reference
		
		DoubleUnaryOperator sqrtUsingMethodRef = Math :: sqrt;
		
		System.out.println(sqrt.applyAsDouble(16));
		System.out.println(sqrtUsingMethodRef.applyAsDouble(36));
		
	}
}
