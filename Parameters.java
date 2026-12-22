interface Calsi{
	int add(int a, int b);
}
public class Parameters {
	public static void main(String[] args) {
		Calsi c=(a,b) ->{
			return a+b;
		};
		System.out.println(c.add(400,23));
	}

}
