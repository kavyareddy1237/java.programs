interface Bird{
	void sound();
	void eat();
	}
class Hen implements Bird{
	public void sound() {
		System.out.println("Good morning");
	}
	public void eat() {
		System.out.println("sheeds");
	}
}
public class Interface {
	public static void main(String[] args) {
		Hen h=new Hen();
		h.sound();
		h.eat();
	}

}
