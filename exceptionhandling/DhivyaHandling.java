package exceptionhandling;

public class DhivyaHandling {
	String bin(int num) {
		 String res=" ";
		while(num>0) {
			res=(num%2)+res;
		num=num/2;
	}
	return res;
  }
public static void main(String[] args) {
	DhivyaHandling n=new DhivyaHandling();
	String res=n.bin(12);
	System.out.println(res);
}	
}

