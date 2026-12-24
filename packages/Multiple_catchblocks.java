package packages;

public class Multiple_catchblocks {
	    public static void main(String[] args) {
	        try {
	            int a = 10 / 0;
	            int arr[] = {10, 24, 23, 14};
	            System.out.println(arr[6]);
	        } catch (ArithmeticException e) {
	            System.out.println("Arithmetic error");
	        } catch (ArrayIndexOutOfBoundsException e) {
	            System.out.println(e.getMessage());
	        } catch (Exception e) {
	            System.out.println("General error");
	        }
	    }
	}

