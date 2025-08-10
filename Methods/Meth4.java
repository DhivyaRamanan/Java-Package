package Methods;
import java.util.Scanner;
public class Meth4{
//without return type without parameter
		void dhivya() {
			Scanner sc = new Scanner(System.in);
			System.out.println("Enter the two inputs");
			int n1=sc.nextInt();
			int n2=sc.nextInt();
			System.out.println("The sum:"+(n1+n2));
			}
//without return type with parameter
		void jeeva(float n1,float n2) {
			float res=n1*n2;
			System.out.println("The product: "+res);
		}
//with return type with parameter
		float hema(int n1,int n2,int n3) {
			int res=n1-n2-n3;
			return res;
		}
//with return type without parameter
		String kavi() {
			String s1="Java";
			String s2="Programming";
			return s1+s2;

		}
		public static void main(String[] args) {
			Meth4 ob=new Meth4();
			ob.dhivya();
			float f1=5.5f;
			ob.jeeva(2,f1);
			float f=ob.hema(25, 5, 10);
			System.out.println("The Difference:"+f);
			String st=ob.kavi();
			System.out.println(st);
			}
	}
