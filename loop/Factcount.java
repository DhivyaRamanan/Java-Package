package loop;
import java.util.Scanner;
public class Factcount {
       public static void main (String[] args) {
    	   Scanner sc = new Scanner(System.in);
    	   System.out.println("Enter a number:");
    	   int count=0;
    	   int n= sc.nextInt();
    	   System.out.println("Factors of given number is:");
    	   for(int i=1;i<=n/2;i++) {
    	   if(n%i==0) {
    		   count++;
    	   System.out.println(i+" ");
    	   }
    	   }
    	   System.out.println("count "+count);
       }
}
