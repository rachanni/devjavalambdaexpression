package comparator.handlingnullvalue;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;

public class NullSafeComparator {


	public static void main(String[] args) {
		
//		Write a null safe comparator of Integers to sort a list of Integer
		
//		Approach 1 - Push all the null values at the end of your list
//		null value > non-null value
		
		Comparator<Integer> comparatornullLast = (i1, i2) ->{
			
			if(i1 == null && i2 == null) {
				return 0;
			}
			if(i1 !=null && i2 == null){
				
				return -1;
				
			}else if(i1 == null && i2 != null) {
				return +1;
			}else {
				
//				ascending order
				return Integer.compare(i1, i2);
				
//				descending order -> no other change
//				return Integer.compare(i2, i1);
			}
			
		};
		
		
//		Approach 2- Place all the null value at the start of List
//		null value < non - null value
		
		Comparator<Integer> comparatorNullFirst= (i1, i2) -> {
			
			if(i1 == null && i2 == null) {
				return 0;
			}else if(i1 == null && i2 != null) {
				return -1;
			}else if(i1 != null && i2 == null) {
				return +1;
			}else {
				
//				ascending order
//				return Integer.compareUnsigned(i1, i2);
				
//				still null first, but other element in descending order
				return Integer.compareUnsigned(i2, i1);
			}
		};
		
		List<Integer> list= Arrays.asList(null, 15, 17, 5,  3, 9, null, 51);
		
		list.sort(comparatornullLast);
		System.out.println(list);
		
		List<Integer> list1= Arrays.asList(null, 15, 17, 5,  3, 9, null, 51);
		list1.sort(comparatorNullFirst);
		System.out.println(list1);
	}
}
