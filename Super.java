class parent{
	int number = 20;
	void show(){
	System.out.println("parent class");
}
}
class child extends parent{
	int number = 30;
	void display() {
		System.out.println(super.number);
		super.show();
	}
}
public class Super {
	public static void main(String[] args) {
		child c=new child();
		c.show();
		c.display();
	}
	

}
