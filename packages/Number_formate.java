package packages;

public class Number_formate {
	
	    public static void main(String[] args) {
	        String name = "abc";
	        try {
	            int number = Integer.parseInt(name);
	            System.out.println(number);
	        } catch (NumberFormatException e) {
	            System.out.println("Error............");
	            System.out.println(e.getMessage());
	        }
	    }
	}
