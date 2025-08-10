package Nested;

import Nested.Outside.Inside;

class Outside{
	void outMeth() {
		System.out.println("Outside class method");
	}
	class Inside{
		void inMeth() {
			System.out.println("Insideclass method");
		}
		static void staticMeth() {
			System.out.println("Inside class Static method");
		}
	}
}
public class StaticClass {
	public static void main(String[] args) {
		Outside out=new Outside();
		out.outMeth();
		Outside.Inside in=new Outside().new Inside();
		in.inMeth();
		Outside.Inside.staticMeth();
		}

}
