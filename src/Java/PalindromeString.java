package Java;

public class PalindromeString {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		String s= "naman";
		 String result=""; 
		for(int i=s.length()-1;i>=0;i--){
			result=result+s.charAt(i);
		}
	//	System.out.println(result);
		if(result.equalsIgnoreCase(s)) {
			System.out.println("String is palindrome");
		}
	}

}
