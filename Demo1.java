
public class Demo1 {
	public static <T>void printArr(T[] arr){
		for(T value: arr) {
			System.out.println(value);
		}
	}
	public static void main(String[] args) {
		Integer[]number= {0,5,3};
		printArr(number);
		String[]name= {"a","b","c"};
		printArr(name);
	}
}
