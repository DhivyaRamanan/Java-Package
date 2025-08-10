package String;

public class Palindrom {
    public static void main(String[] args) {
        String st1="RacecaR";
        String rev="";
        int n=st1.length();
        for(int i=n-1;i>=0;i--) {
            rev+=(st1.charAt(i));
        }
        if(rev.equals(st1)) {
            System.out.println(st1+" is a palindrome.");
        }
        else {
            System.out.println(st1+" is not a palindrome.");
        }
    }
}

