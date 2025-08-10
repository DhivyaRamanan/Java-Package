package String;

public class MostRepChar{
	public static void main(String[] args) {
		String st="Cricket is a GOOD sports in 2025";
		int arr[]=new int[128];
		for(char ch:st.toCharArray()) {
			arr[ch]++;
		}
		int max=arr['A'];
		char c='A';
		for(int i='A';i<'Z';i++) {
			if(arr[i]>max) {
				max=arr[i];
				c=(char)(i);
			}
		}
		System.out.println(c+" : "+max);
	}
	}

