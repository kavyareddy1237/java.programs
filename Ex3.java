import java.util.*;
import java.util.stream.Collectors;
public class  Ex3{
	public static void main(String[] args) {
		List<Integer> number=Arrays.asList(10,20,30,90,50);
		String result=number.stream()
		.filter(n->n > 25)
		.map(String::valueOf)
		.collect(Collectors.joining(" "));
		System.out.println(result);
	}

}