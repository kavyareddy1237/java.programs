class Box<T>{
	private T value;
		public void setValue(T value){
			this.value=value;
			}
		public T getValue() {
			return value;
		}
}
public class Generic {
	public static void main(String[] args) {
		Box<Integer>b1=new Box<>();
		b1.setValue(100);
		Box<String>b2=new Box<>();
		System.out.println(b1.getValue());
		b2.setValue("kavya");
		System.out.println(b2.getValue());
	}
}
