interface Datat<T>{
	void display(T value);
}
class MyDat<T> implements Datat<T>{
	public void display (T value) {
		System.out.println(value);
	}
}
public class Intere1 {
	public static void main(String[] args) {
		MyDat<Integer> ob=new MyDat<>();
		ob.display(100);
		MyDat<String> ob2=new MyDat<>();
		ob2.display("kavya");
	}

}
