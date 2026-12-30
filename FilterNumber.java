package streamApI;
import java.util.*;
public class FilterNumber {
	public static void main(String[] args) {
		List<Integer> numbers=Arrays.asList(10,15,20,24,54,60);
		numbers.stream()
		.filter(n->n%2==0)
		.forEach(System.out::println);
	}
}
