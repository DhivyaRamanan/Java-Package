package recursion;
public class RecursionOdd{
	static void meth(int n) {
		if(n>0) {
			meth(n-2);
			System.out.println(n);
}}
	public static void main(String[] args) {
		int n=15;
		System.out.println("By using recursion meth");
		meth(n%2==0?--n:n);
		System.out.println("Method terminated");                         }}
