import java.util.*;
import java.util.Map.Entry;

public class Map {
	public static void main(String[] args) {
		LinkedHashMap<Integer, String> s=new LinkedHashMap<>();
		s.put(91, "kavya");
		s.put(32, "manisha");
		s.put(76, "purvi");
		s.put(68, "sai");
		s.put(43, "vithika");
		System.out.println(s);
		System.out.println(s.containsKey(44));
		System.out.println(s.containsValue("purvi"));
		System.out.println(s.size());
		s.remove(68,"sai");
		System.out.println(s);
		System.out.println(s.replace(91,"kavya", "appu"));
		System.out.println(s);
		System.out.println(s.getOrDefault(99,"kamala"));
		System.out.println(s.entrySet());
		System.out.println(s);
		s.clear();
		System.out.println(s);
		for (Entry<Integer, String> entry:s.entrySet()) {
			System.out.println(entry.getKey() + entry.getValue());
		}
		
		
		
				
		
	}

}
