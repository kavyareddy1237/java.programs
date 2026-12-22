import java.util.*;
public class Tree {
	public static void main(String[] args) {
		TreeSet<Integer> marks=new TreeSet<>();
			marks.add(40);
			marks.add(59);
			marks.add(70);
			marks.add(80);
			marks.add(86);
			System.out.println(marks);
			marks.first();
			System.out.println(marks.first());
			marks.last();
			System.out.println(marks.last());
			marks.higher(60);
			System.out.println(marks.higher(60));
			
			
	}

}
