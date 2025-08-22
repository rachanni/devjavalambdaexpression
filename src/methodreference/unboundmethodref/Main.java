package methodreference.unboundmethodref;

import java.util.function.BiFunction;

public class Main {

	
	public static void main(String[] args) {
		
		BiFunction<String, String, Integer> indexOfGivenWord = (setence, word) -> setence.indexOf(word);
		
		String sentence = "Ravi is gentle man";
		
		System.out.println(indexOfGivenWord.apply(sentence, "gentle"));
		
//		using unbound method reference
		BiFunction<String, String, Integer> indexOfGivenWordUsingRef= String :: indexOf;
		System.out.println(indexOfGivenWordUsingRef.apply(sentence, "gentle"));
		
	}
}
