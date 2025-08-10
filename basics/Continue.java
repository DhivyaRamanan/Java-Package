package basics;
import java.util.Scanner;
public class Continue {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("enter the element");
		int n = sc.nextInt();
		for(int i=1;i<10;i++) {
			if(i==n) {
				System.out.println("skiping the element:" +i+ " Move to the next");
				continue;
			}
			System.out.println(i+ " ");
		}
	}

}


