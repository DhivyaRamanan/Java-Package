package TwoDarr;
import java.util.Scanner;
public class ColRow {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		String arr[][]= {{"Dhivya","Jeeva"},
				         {"Hema","Anoshika"},
				         {"Aparajitha","Thilak"}};
		for(int col=0;col<arr[0].length;col++) {
			for(int row=0;row<arr.length;row++) {
				System.out.print(arr[row][col]+" ");
			}
			System.out.println();
		}
	}

}
