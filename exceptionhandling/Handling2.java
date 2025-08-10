package exceptionhandling;

public class Handling2{
    public static void main(String[] args) {
    	try {
    		int n=10;
    		String st="Dhivya";
    		System.out.println("Before Division");
    		System.out.println(n/0);
    		char ch=st.charAt(10);
    		System.out.println("Line after Division");
    	}
    	catch(StringIndexOutOfBoundsException e) {
    		System.out.println("It's string error");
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
