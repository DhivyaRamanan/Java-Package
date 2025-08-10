package Nested;
class Outer{
	void outMeth() {
		System.out.println("outer class method");
	}
	class Inner{
		void inMeth() {
			System.out.println("Innerclass method");
		}
	}
}
public class NestedClass {
	public static void main(String[] args) {
		Outer out=new Outer();
		out.outMeth();
		Outer.Inner in=new Outer().new Inner();
		in.inMeth();
	}

}
