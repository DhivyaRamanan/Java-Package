package ArrayPractice;
	import java.util.Arrays;
import java.util.Scanner;
	public class SumOf2D {
		public static void main(String[] args) {
			    Scanner sc=new Scanner(System.in);
			    int a[][]= {{1,2,3},{4,5,6},{7,8,9}};
			    int b[][]= {{3,3,4},
			    		{1,2,3},
			    		{3,2,1}};
			    int res[][]=new int[a.length][a[0].length];
			    for(int r=0;r<a.length;r++) {
			    	for(int c=0;c<a[r].length;c++) {
			    		res[r][c]=a[r][c]+b[r][c];
			    	}
			    }
			    for(int r=0;r<a.length;r++) {
			    	System.out.println(Arrays.toString(res[r]));
			    }
		}
	}


