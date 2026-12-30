package streamApI;
import java.util.*;
import java.util.stream.Collectors;
public class collect {
	public static void main(String[] args) {
		List<Integer> number=Arrays.asList(12,34,56,78,32,89);
		String result=number.stream()
				.filter(n->n >10)
				.map(String::valueOf)
				.collect(Collectors.joining(" "));
		System.out.println(result);
	}

}
