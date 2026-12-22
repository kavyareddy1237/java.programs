interface invitation{
	void display(String name);
}
public class Ex1 {
	public static void main(String[] args) {
		invitation m= name-> {
			System.out.println("Welcom to "+ name);
			
		};
		m.display(" My Home");
	}

}
