@FunctionalInterface
interface Call{
	void display();
}
public class Functional_interface {
	public static void main(String[] args) {
		Call c=new Call() {
			public void display() {
				System.out.println("i am kavya");
			}
		};
		c.display();
	}

}
