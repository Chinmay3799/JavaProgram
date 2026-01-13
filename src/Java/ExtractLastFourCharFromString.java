package Java;

public class ExtractLastFourCharFromString {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		String s = "www.website.com";
		
		String fin = s.substring(0,4); //end index exclusive
		
		System.out.println(fin);
		String fnl = s.substring(s.length()-4, s.length());
		
		System.out.println(fnl);
	}

}
