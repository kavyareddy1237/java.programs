abstract class Animal{
	abstract void sound();
	void eat() {
		System.out.println("animal is eat curdrice");
	}
}
class Germanshepad extends Animal{
	void sound() {
		System.out.println("bow bow");
	}
	
}
class ragdoll extends Animal{
	void sound() {
		System.out.println("meow");
	}
}

public class Abstraction {
	public static void main(String[] args) {
		Germanshepad a=new Germanshepad();
		a.sound();
		a.eat();
		ragdoll d=new ragdoll();
		d.sound();
	}

}
