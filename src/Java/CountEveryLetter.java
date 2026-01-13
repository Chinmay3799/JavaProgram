package Java;

public class CountEveryLetter {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		String s = " i am good   boy";
		int count=0;
		for(int i=0; i<s.length();i++) {
			if(s.charAt(i)!=' ') {
				count++;
			}
		}
		
		System.out.println(count);
	}

}
