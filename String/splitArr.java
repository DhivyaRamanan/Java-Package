package String;

public class splitArr {
	public static void main(String[] args) {
		String st1="Jeeva plays good cricket in ground and he is a bowler";
		String stArr[]=st1.split(" ");
		String res="";
		for(String s:stArr) {
			char ch=s.charAt(0);
			if(ch>='a'&&ch<='z') {
				ch=(char)(ch-32);
			}
			res+=ch;
			for(int i=1;i<s.length();i++) {
				res+=s.charAt(i);
			}
		res+=" ";
	}
    System.out.println(res);
	}
}
