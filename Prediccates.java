import java.util.function.Predicate;

public class Prediccates {
	public static void main(String[] args) {
		Predicate <Integer> checkEven = n -> n % 2 == 0;
		System.out.println(checkEven.test(20));
		System.out.println(checkEven.test(46));

	}

}
