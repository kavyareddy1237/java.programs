import java.util.function.Consumer;

public class Consume {
	public static void main(String[] args) {
		Consumer<String> s= name -> System.out.println("Student "+name);
		s.accept("kavya");
		Consumer<Integer> s1= marks -> System.out.println("Student "+marks);
		s1.accept(87);

	}

}

