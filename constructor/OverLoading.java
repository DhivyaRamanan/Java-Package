package constructor;

public class OverLoading {
	void meth() {
		System.out.println("Without para");
	}
	void meth(float a,int b) {
		System.out.println(a+b);
	}
	void meth(int a,float b) {
		System.out.println(a-b);
	}
	public static void main(String[] args) {
		OverLoading es=new OverLoading();
		es.meth(2.5f,2);
	}

}
