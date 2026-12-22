import java.util.*;
public class Demoh {
	public static void main(String[] args) {
		Set <String> name=new HashSet<>();
		name.add("sheep");
		name.add("goat");
		name.add("cattle");
		System.out.println(name);
		System.out.println(name.contains("sheep"));
		name.remove("goat");
		System.out.println(name);
		System.out.println(name.isEmpty());
		name.clear();
		System.out.println(name);
	}
}
