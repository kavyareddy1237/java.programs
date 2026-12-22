package kavya;
import java.util.*;
public class Demo1 {

	public static void main(String[] args) {
		Map<Integer,String> s=new HashMap<>();
		s.put(101, "kavya");
		s.put(102, "padhu");
		s.put(103, "jyothi");
		System.out.println(s.get(101));
		System.out.println(s.containsKey(102));
		System.out.println(s.containsValue("jyothi"));
		System.out.println(s.size());
		s.remove(101);
		System.out.println(s);
	}

}
