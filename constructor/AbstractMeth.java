package constructor;
abstract class Hotel{
	Hotel(){
		System.out.println("home constructor");
	}
	abstract  void sambar();
	void dosa() {
		System.out.println("dosa in front of visitors");
		
	}
}
abstract class Kitchen extends Hotel{
	Kitchen(){
		System.out.println("kitchen constructor");
	}
	abstract void sambarPodi();
	void sambar(){
		System.out.println("secret recipe of sambar cooked inside the kitchen");
	}
}
class Home extends Kitchen{
	Home(){
		
		System.out.println("home constructor");
	}
	void sambarPodi(){
		System.out.println("sambar podi made secreatly in home");
	}
}
public class AbstractMeth {
    public static void main(String[]args) {
    	Hotel h=new Home();
    	h.dosa();
    	h.sambar();
    }
}