package constructor;
class dhivyaMom{
	void MomCar() {
		System.out.println("it's DhivyaMom's car");	
	}
}
class dhivya extends DhivyaMom{
	void dhivyaCar() {
		System.out.println("it's Dhivya's car");
	}
}
class DhivyaSis extends DhivyaMom{
	void dhivyaSisCar() {
		System.out.println("it's Dhivya's Sis's car");
	}
}
public class Hierarchial{
	public static void main(String[] args) {
		Dhivya dh=new Dhivya();
		dh.MomCar();
		dh.MomCar();
		DhivyaMom dm=new DhivyaMom();
		dh.MomCar();
	}
}