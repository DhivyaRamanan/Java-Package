package String;

public class FreqofCharr{
	public static void main(String[] args) {
		String st="Jeeva plays a good cricket in ground and he is good bowler";
		char ch='o';
		int count=0;
		for(char c:st.toCharArray()) {
		if(c==ch) {
			count++;
		}
		}
		System.out.println(ch+" : "+count);
		}
}
