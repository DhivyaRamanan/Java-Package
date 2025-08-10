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
	public void MomCar() {
		// TODO Auto-generated method stub
		
	}
}
class DhivyaSon extends Dhivya{
	long sonph=979997841;
	void sonPhone() {
		System.out.println("it's Dhivya's son's phone");
	}
}
public class MultiLevel{
	public static void main(String[] args) {
		Dhivya dh=new Dhivya();
		dh.MomPhone();
		dh.phone();
		DhivyaMom dm=new DhivyaMom();
		dh.MomPhone();
	}
}
