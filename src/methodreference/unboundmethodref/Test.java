package methodreference.unboundmethodref;

import java.util.function.Function;
import java.util.function.ToIntFunction;

public class Test {

	public static void main(String[] args) {
		
		
		
		Function<String, Integer> lengthOfString= s -> s.length();
		
		System.out.println(lengthOfString.apply("ravi"));
		
//		Using ToIntFunction  -> b/c return type is int
		ToIntFunction<String> lengthOfStringUsingToInt = s -> s.length();
		System.out.println(lengthOfStringUsingToInt.applyAsInt("ramesh"));
		
//		Using unbound method reference
		ToIntFunction<String> lengthOfStringUsingUnboundMethRef= String :: length;
		System.out.println(lengthOfStringUsingUnboundMethRef.applyAsInt("mom"));
	}
}
