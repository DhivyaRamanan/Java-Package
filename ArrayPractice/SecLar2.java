package ArrayPractice;
import java.util.Scanner;
public class SecLar2 {
	int secLarge(int arr[]) {
	int max=arr[0],smax=arr[0];
	for(int i=1;i<arr.length;i++) {
		if(max<arr[i]) {
			smax=max;
			max=arr[i];
		}
		else if(smax<arr[i]) {
			smax=arr[i];
		}
	}
	return smax;
	}
	public static void main(String[] args) {
		SecLargest ob=new SecLargest();
		int arr[]= {5,2,9,4,9,9,13,12};
		int res=ob.secLarge(arr);
		System.out.println(res);
	}

}
