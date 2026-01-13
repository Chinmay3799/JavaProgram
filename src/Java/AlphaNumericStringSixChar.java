package Java;

import java.util.UUID;

public class AlphaNumericStringSixChar {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		String s = UUID.randomUUID().toString();   //36
	 s= s.replace("-","");
		 s=s.substring(0,6);
		 System.out.println(s);
	}

}
