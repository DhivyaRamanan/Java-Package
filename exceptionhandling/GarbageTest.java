package exceptionhandling;

public class GarbageTest {
    public void finalize() {
    	System.out.println("object is garbage collection");
    }
    public static void main(String args[]) {
    	GarbageTest s1=new GarbageTest();
    	GarbageTest s2=new GarbageTest();
    	s1=null;
    	s2=null;
    	System.gc();
    }
}
