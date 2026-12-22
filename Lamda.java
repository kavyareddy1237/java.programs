
public class Lamda {
	public static void main(String[] args) {
		Runnable r=()->{
			System.out.println("hi");
		};
		Thread t=new Thread();
		t.start();
		r.run();
	}

}
