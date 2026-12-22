import java.util.*;

public class Linked {
	public static void main(String[] args) {
		LinkedList<String> L1=new LinkedList<>();
			L1.add("song1");
			L1.add("song2");
			L1.addFirst("unfav");
			L1.addLast("fav");
			System.out.println(L1);
			L1.removeFirst();
			System.out.println(L1);
			System.out.println(L1.getFirst());
			}
}
			
