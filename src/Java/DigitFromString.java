package Java;

public class DigitFromString {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		String s = "asdadB1293Basd425444";
		
		for(int i=0;i<s.length();i++) {
			if(Character.isDigit(s.charAt(i))) {
				System.out.print(s.charAt(i));
			}
		}
	}

}
