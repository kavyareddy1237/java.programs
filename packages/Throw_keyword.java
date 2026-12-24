package packages;

public class Throw_keyword {

		
	    public static void main(String[] args) {
	        int age = 29;
	        if (age <= 19) {
	            throw new ArithmeticException("Not eligible for the data");
	        }
	        System.out.println("Eligible for vote");
	    }
	}


