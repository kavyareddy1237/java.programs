import java.util.*;
public class List {
	public static void main(String[] args) {
		ArrayList<String> s=new ArrayList<>();
		s.add("kavya");
		s.add("padhu");
		s.add("jyothi");
		s.add("babitha");
		System.out.println("students" + s);
		System.out.println(s.get(1));
		s.set(3, "aparna");
		System.out.println("students" + s);
		s.remove(0);
		System.out.println("students" + s);
		System.out.println(s.size());
		System.out.println("present"+s.contains("kavya"));
		}
	}
