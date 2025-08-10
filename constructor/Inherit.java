package constructor;
class DhivyaMom{
	void MomPhone() {
	System.out.println("it's mom's phone");	
	}
	}
class Dhivya extends DhivyaMom{
	long Momph=999999991;
	void phone() {
     	System.out.println("it's Dhivya's phone");
	}
}
public class Inherit {
	public static void main(String[] args) {
		Dhivya dh=new Dhivya();
		dh.MomPhone();
		dh.phone();
		DhivyaMom dm=new DhivyaMom();
		dh.MomPhone();
	}
}
