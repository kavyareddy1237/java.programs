class Vehicle{
	void sound() {
		System.out.println("animal makes sound");
	}
}
class german extends Vehicle{
	void sound() {
		System.out.println("boww bowww");
	}
}
class jamunapuri extends Vehicle{
	void sound() {
		System.out.println("meow");
	}
}
public class Runtime {
	public static void main(String[] args) {
		Vehicle a;
		a= new german();
		a.sound();
		a=new jamunapuri();
		a.sound();
		
	}
}
