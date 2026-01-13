package Java;

public class RemoveVowels {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		String s = "i am learning";
		String vowels = "aeiouAEIOU";
		
		StringBuffer sb = new StringBuffer();
		for(char c: s.toCharArray()) {
			if(vowels.indexOf(c)==-1) {
				sb.append(c);
			}
		}
		System.out.println(sb);
	}

}
