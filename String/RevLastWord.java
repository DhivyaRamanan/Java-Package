package String;
import java.util.Arrays;
public class RevLastWord {
    String rev(String st) {
        String res="";
        for(int i=0;i<st.length();i++) {
            char ch=st.charAt(i);
            res=ch+res;
        }
        return res;
    }
        String revWord(String st) {
            String stArr[]=st.split(" ");
            System.out.println(Arrays.toString(stArr));
            String ret="";
            for(String s:stArr) {
                ret=ret+rev(s)+"";
            }
            return ret.trim();
        }
    
    public static void main(String[] args) {
        String st="I love Pizza";
        RevSplit r= new RevSplit ();
        System.out.println(r.revWord(st));
    
    }}
String revLastWord(String st) {
	int i;
	char ch;
	char chArr[]=st.toCharArray();
	for(i=chArr.length-1;i>=0;i--) {
		ch=chArr[i];
		if(ch==' ') {
			break;
		}
	}
	String s=st.substring(0,i)+" "+rev(st.substring(i+1));
	return s;
	}
public static void main(String[] args) {
	String st="Java is a good programming language";
	RevLastWord r=new RevLastWord();
	System.out.println(r.revWord(st));
	System.out.println();
}