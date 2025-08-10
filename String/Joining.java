package String;

public class Joining {
	public static void main(String[] args)
	{
		String st="Jeeva is good cricketer";
		String atArr[]=st.split(" ");
		String st1=String.join(" ", atArr);
		System.out.println(st1);
	}
}
