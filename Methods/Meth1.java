package Methods;
import java.util.Scanner;
public class Meth1 {
	//without return type without parameter
		void dhivya() {
			Scanner sc = new Scanner(System.in);
			System.out.println("Enter the two inputs");
			int n1=sc.nextInt();
			int n2=sc.nextInt();
			System.out.println("THe sum:"+(n1+n2));
			
		}
		public static void main(String[] args) {
			Meth1 ob=new Meth1();
			ob.dhivya();
			System.out.println("Method executed");
		}
	}


