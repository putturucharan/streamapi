package streamApI;
import java.util.function.Consumer;
public class Consumer2 {
	public static void main(String[] args) {
		Consumer<Integer> s=number ->System.out.println("Number: "+number);
		s.accept(10);
	}
}