package Interface;
interface Wife{
	void chutney();
}
interface Mother{
	void chutney();
}
class Me implements Mother,Wife{
	public void chutney() {
		System.out.println("Chutney preparred by me");
	}
}
public class MultipleInheritance {
	public static void main(String[] args) {
		Me food=new Me();
		food.chutney();
	}
}
