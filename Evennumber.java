package streamApI;
import java.util.*;
public class Evennumber {
	public static void main(String[] args) {
		List<Integer> numbers=Arrays.asList(10,20,25,35,40,50,55);
		numbers.stream()
		.filter(n -> n%2 ==0)
		.forEach(System.out::println);
		
	}

}
