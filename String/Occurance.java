package String;

public class Occurance {
	public static void main(String[] args) {
		String st="cricket";
		char ch,c;
		int count=0;
		String chk="";
		for(int i=0;i<st.length();i++) {
			ch=st.charAt(i);
			count=0;
			if(chk.indexOf(ch)>=0) {
				continue;
			}
			    chk+=ch;
			    for(int j=0;j<st.length();j++) {
				c=st.charAt(j);
				if(ch==c) {
					count++;
				}
			}
			System.out.println(ch+" : "+count);
		}
	}}

