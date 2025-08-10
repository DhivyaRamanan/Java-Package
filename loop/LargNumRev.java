package loop;

public class LargNumRev {
	public static void main(String[] args) {
	int num=5921;
	int max=num%10;
	int rev=0;
	while(num!=0) {
		int rem=num%10;
		if(max<rem) {
			max=rem;
		}
		num=num/10;
	}
	System.out.println("The maximum num is:"+max);
}
}
