package constructor;

public class Constructorrrrr {
	int roll;
	String name;
	Constructorrrrr(){
		System.out.println("Default Constructor");
	}
	Constructorrrrr(int r,String n){
		roll=r;
		name=n;
	}
	Constructorrrrr(String n,int r){
		roll=r;
		name=n;
	}
	void disp() {
		System.out.println("Name: "+name+"  Roll: "+roll);
	}
public static void main(String[] args) {
	Constructorrrrr[] s= new Constructorrrrr[60];
	s[0]=new Constructorrrrr(26, "Dhivya");
    s[1]=new Constructorrrrr();
    s[2]=null;
	for(Constructorrrrr i:s) {
		System.out.println(i);}
}}
