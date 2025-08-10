package loop;
import java.util.Arrays;
public class OccurenceOfArr {
	public static void main(String[] args) {
		int num=592129;
		int arr[]=new int[10];
		while(num!=0) {
			int rem=num%10;
			arr[rem]++;
			num=num/10;
		}
		System.out.println(Arrays.toString(arr));
		int max=arr[0];
		int ind=0;
		for(int i=1;i<arr.length;i++){
			if(max<=arr[i]) {
				max=arr[i];
			}
		}
		System.out.println("Value Occured "+max+" times in the array");
		for(int i=0;i<arr.length;i++) {
			if(arr[i]==max) {
				System.out.println(i);
			}
		}
	}
}
