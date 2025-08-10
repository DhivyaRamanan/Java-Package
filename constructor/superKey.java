package constructor;
class OldOldNgp{
	OldOldNgp(){
		System.out.println("Grand parent constructor");
	}
	OldOldNgp(int n){
		System.out.println(" Parameterized Grand parent constructor");
}
class OldNgp extends OldOldNgp{
	final int num=25;
	OldNgp(){
		super();
		System.out.println("Parent class Constructor");
	}
	OldNgp(int n){
		System.out.println("Parameterised parent class constructor");
	}
	static void rules() {
		System.out.println("Id mandatory and timing upto 4:00pm");
	}
}
class NewNgp extends OldNgp{
	int num=50;
	NewNgp(){
		super(10);
		System.out.println("            ");
	}
}

public class superKey {
     public static void main(String[] args) {
    	 NewNgp es=new NewNgp();
    	 System.out.println("        ");
     }
}
