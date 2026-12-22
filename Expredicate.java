import java.util.function.Predicate;

public class Expredicate {
public static void main(String[] args) {
	Predicate<Integer> pass=mark->mark >=40;
	System.out.println(pass.test(10));
	System.out.println(pass.test(40));
	
}
}
