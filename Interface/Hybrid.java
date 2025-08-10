package Interface;
interface Family{
	void cooking();
}
interface Wife extends Family{
	void chutney();
}
class Me implements Mother,Wife{
	public void cooking() {
		System.out.println("It's safe to cook by self");
	}
	public void chutney() {
		System.out.println("Prepared chutney by me");
	}
}
public class Hybrid {
	public static void main(String[] args) {
		Me food=new Me();
		food.chutney();
	}

}
