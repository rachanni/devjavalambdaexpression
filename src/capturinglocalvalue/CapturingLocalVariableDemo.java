package capturinglocalvalue;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Consumer;

//https://chatgpt.com/share/68a4b896-f58c-8002-8698-1dbff7f420df

public class CapturingLocalVariableDemo {

	public static void main(String[] args) {
		
		Product p1= new Product();
		p1.setProductTitle("Mobile");
		p1.setPrice(10000);
		
		
		Product p2= new Product();
		p1.setProductTitle("tv");
		p1.setPrice(75000);
		
		
		Product p3= new Product();
		p1.setProductTitle("Washing Machine");
		p1.setPrice(40000);
		
		Product p4= new Product();
		p1.setProductTitle("Sofa");
		p1.setPrice(150000);
		
		Product p5= new Product();
		p1.setProductTitle("Laptop");
		p1.setPrice(250000);
		
		List<Product> list= new ArrayList<Product>();
		list.add(p1);
		list.add(p2);
		list.add(p3);
		list.add(p4);
		list.add(p5);
		
		
		int x= calculateTotalPrice(list);
		System.out.println("Total Price: "+x);
	}
	
	public static int calculateTotalPrice(List<Product> products) {
		
		int totalPrice =0;
		
//		Local variable totalPrice defined in an enclosing scope must be final or effectively final
//		we are getting error b/c lambda cannot modify variable defined outside their body.
//		They can read them as long as they are final., that is, immutable.
//		This process of accessing variable is called capturing: lambda cannot capture variables, they can
//		only capture values. A final variable is in fact a value.
//		Consumer<Product> consumer= product -> totalPrice = totalPrice + product.getPrice();
		
		
		Consumer<Product> consumer= product -> {
			
//			this alternative will not work either.
			int sum =0;
			sum = sum + product.getPrice();
		};
		
		for(Product product: products) {
			consumer.accept(product);
		}
//		return sum;
		return 1;
	}
}
