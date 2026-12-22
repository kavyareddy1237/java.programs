class Bat<T,U>{
	private T value;
	private U name;
		public void setValue(T value, U name){
			this.value=value;
			this.name=name;
			}
		public T getValue() {
			return value;
		}
		public U getname() {
			return name;
		}
}
public class Bag {
	public static void main(String[] args) {
		Bat<Integer,String>b1=new Bat<>();
		b1.setValue(100,"kavya");
		System.out.println(b1.getname());
		Bat<String,Integer>b2=new Bat<>();
		b2.setValue("kavya",3000);
		System.out.println(b2.getValue());
	}
}
