package Java;

public class PalindromeRecursion {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		String s = "ama";
		boolean result = isPalindrome(s);
		System.out.println(s+ " is palindrome= "+result);
	}
	
	public static boolean isPalindrome(String str) {
		
		if(str==null) {
			return false;
		}
		if(str.length()==1) {
			return true;
		}
		
		String first = str.substring(0,1);
		String last = str.substring(str.length()-1,str.length());
		if(!first.equals(last)) {
			return false;
		}else
		return isPalindrome(str.substring(1,str.length()-1)) ;  //calling function itself
	}

}
