import java.util.LinkedHashMap;
public class hash {
	public static void main(String[] args) {
		LinkedHashMap<Integer,String>s=new LinkedHashMap<>();
		s.put(14, "sai");
		s.put(24, "manisha");
		s.put(80, "kavya");
		s.put(68, "purvi");
		Object[] key=s.keySet().toArray();
		for(int i=0;i<key.length;i++) {
			Integer Keys=(Integer)key[i];
			String values=s.get(Keys);
			System.out.println("Id : "+Keys+"Name : "+values);
		}
	}

}
