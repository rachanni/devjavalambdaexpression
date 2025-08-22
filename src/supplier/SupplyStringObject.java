package supplier;

import java.util.function.Supplier;

public class SupplyStringObject {
	
	public static void main(String[] args) {
		
		Supplier<String> supplier= () -> "Hello Duke!";
		System.out.println(supplier.get());
	}

}
