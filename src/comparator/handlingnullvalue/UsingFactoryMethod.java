package comparator.handlingnullvalue;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;

public class UsingFactoryMethod {

	
	public static void main(String[] args) {
		
		Comparator<Integer> naturalOrder= Comparator.naturalOrder();
		
		Comparator<Integer> naturalOrderNullLast = Comparator.nullsLast(naturalOrder);
		
		Comparator<Integer> naturalOrderNullFirst= Comparator.nullsFirst(naturalOrder);
		
		List<Integer> list= Arrays.asList(null, 15, 17, 5,  3, 9, null, 51);
		
//		list.sort(naturalOrderNullLast);
		list.sort(naturalOrderNullFirst);
		System.out.println(list);
	}
}
