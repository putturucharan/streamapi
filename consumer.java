package streamApI;
import java.util.function.Consumer;
class Demo1{
	static void display(String name) {
		System.out.println(name);
	}

	public static void main(String[] args) {
		Consumer<String> c=Demo1::display;
		c.accept("java");
	}

}
