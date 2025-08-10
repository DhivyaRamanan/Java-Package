package exceptionhandling;

public class Handling {
    public static void main(String[] args) {
    	try {
    		int n=10;
    		System.out.println("Before Division");
    		System.out.println(n/0);
    		System.out.println("Line after Division");
    	}
    	catch(ArithmeticException e) {
    		System.out.println("It's Arith excep");
    	}
    	catch(Exception e) {
    		System.out.println(e);
    	}
    	System.out.println("Program after Handling Exception");
 
    }
}
