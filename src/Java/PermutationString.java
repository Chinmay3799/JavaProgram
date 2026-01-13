package Java;

public class PermutationString {
	public static void permut(String s,String prefix) {
		 if (s.length() == 0) {
		        System.out.println(prefix);
		    } else {
		    	for(int i=0;i<s.length();i++) {
		    	String	rem = s.substring(0,i)+s.substring(i+1);
		    		
		    		permut(rem,prefix+s.charAt(i));
		    	}
		    }
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		String s ="abc";
		 
		permut(s,"");
	}

}
