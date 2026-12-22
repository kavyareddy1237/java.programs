interface Mobile{
	int sub(int a, int b);
}
public class Curly {
public static void main(String[] args) {
		Mobile c=(a,b)-> a-b;
		System.out.println(c.sub(20,40));
}

}

//ex2
//interface Phone{
//	int multiply(int a, int b);
//}
//public class Curly {
//	public static void main(String[] args) {
//		Phone c=(a,b)-> a*b;
//		System.out.println(c.multiply(20,40));
//	}

//}