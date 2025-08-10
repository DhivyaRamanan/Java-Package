package looping;
import java.util.Scanner;
public class Label {
	public static void main(String[] args) {
	 Scanner sc = new Scanner(System.in);
	 int count=0;
	 for(int i=4;i>=1;i--) {
		 for (int j=i;j>=1;j--) {
			 System.out.println(++count+" ");
		 }
		 System.out.println();
	 }
	}
}
