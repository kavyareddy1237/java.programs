package kavya;
import java.util.*;

public class List {
	    public static void main(String[] args) {
	        ArrayList<String> a1 = new ArrayList<>();

	        System.out.println("Student Names:");
	        a1.add("Kavya");
	        a1.add("sai");
	        a1.add("manisha");
	        a1.add("purvi");
	        a1.add("vithika");
	        a1.add(2, "janu");
	        a1.forEach(b -> System.out.println(b));
	        System.out.println(a1.size());
	    }
	}
