package constructor;
abstract class Hotel{
	abstract  void sambar();
	void dosa() {
		System.out.println("dosa in front of visitors");
		
	}
}
abstract class Kitchen extends Hotel{
	abstract void sambarPodi();
	void sambar(){
		System.out.println("secret recipe of sambar cooked inside the kitchen");
	}
}
class Home extends Kitchen{
	void sambarPodi(){
		System.out.println("sambar podi made secreatly in home");
	}
}
public class Abstract {
    public static void main(String[]args) {
    	Hotel h=new Home();
    	h.dosa();
    	h.sambar();
    }
}
