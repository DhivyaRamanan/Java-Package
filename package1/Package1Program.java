package package1;
import package2.Package2program;
public class Package1Program {
	//default access specifier
	void mul(int n1,int n2) {
		System.out.println(n1*n2);
	}
	//protected access specifier
	protected void sub(int n1,int n2) {
		System.out.println(n1-n2);
	}
	//private access specifier
	private void div(int n1,int n2) {
		System.out.println(n1/n2);
	}
	public static void main(String[] args) {
		Package1Program p1p=new Package1Program();
			p1p.mul(10,20);
			p1p.sub(5,2);
			p1p.div(5,2);
		
	}
}
