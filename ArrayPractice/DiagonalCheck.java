package ArrayPractice;
import java.util.Arrays;
import java.util.Scanner;
public class DiagonalCheck {
	boolean diagonalCheck(int arr[][]) {
		for(int i=0;i<arr.length;i++) {
			for(int j=0;j<arr[i].length;j++) {
				if((i==j&&arr[i][j]!=1)||(i!=j)&&arr[i][j]!=0) {
					return false;
				}
			}
		}
		return true;
	}
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		int arr[][]= {{1,0,0,0},
				{0,1,0,0},
				{0,0,1,0},
				{0,0,0,1}};
		DiagonalCheck r=new DiagonalCheck();
		if(r.diagonalCheck(arr)) {
			System.out.println("Diagonal Element");
		}
		else {
			System.out.println("Not a Diagonal Element");
		}
	}

}
