package exceptionhandling;

public class FinalHandling{
    public static void main(String[] args) {
    	try {
    		int arry=new int(5);
    		
    	catch(ArrayIndexOutOfBoundsException e) {
    		System.out.println("It's array error");
    	}
    	catch(StringIndexOutOfBoundsException e) {
    		System.out.println("It's String error");
    		return;
    	}
    	catch(ArithmeticException e) {
    		System.out.println("It's Arith excep");
    	}
        finally {
    	System.out.println("Program after Handling Exception");
        }
    }
}
