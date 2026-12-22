import java.util.*;
public class Streame_x1 {
	public static void main(String[] args) {
		List<Integer> number=Arrays.asList(10,20,30,90,50);
		number.stream()
		.filter(n->n > 25)
		.forEach(System.out::println);
	}

}
