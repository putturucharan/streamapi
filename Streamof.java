package streamApI;
import java.util.stream.*;
public class Streamof {
	public static void main(String[] args) {
		Stream<String> s=Stream.of("Svpcet","Svpp","Java");
		s.forEach(System.out::println);
	}

}