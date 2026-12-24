package packages;

public class Nested_trycatch {
	
	    public static void main(String[] args) {
	        try {
	            System.out.println("Outer try");
	            try {
	                int a = 10 / 0;
	            } catch (ArithmeticException e) {
	                System.out.println("inner catch");
	            }
	            int arr[] = {10, 20};
	            System.out.println(arr[8]);
	        } catch (ArrayIndexOutOfBoundsException e) {
	            System.out.println(e.getMessage());
	        }
	    }
	}

