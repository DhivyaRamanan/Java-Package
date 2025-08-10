package looping;
import java.util.Scanner;
public class NestedLoop {
	public static void main(String[] args) {
		int i=1,j=1;
		while(i<=3) {
			while(j<=3) {
				System.out.print(i+""+j+"");
				j++;
			}
		i++;
			System.out.println();
		}
}
	}

