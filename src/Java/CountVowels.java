package Java;

public class CountVowels {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		int i= 3;
		int j=12;
		
		int k=1;
		int result = 0;
		while(k<=j) {
			result = result+i;
			k++;
		}
		System.out.println(result);
		
		
/*		
		String s= "automation";
		s.toLowerCase();	
		int count=0;
		//Use set if we wat to print unique count of vowels
		for(int i= 0;i<s.length();i++) {
			char c= s.charAt(i);
			
			if(c == 'a' || c=='e'|| c=='i' || c=='o' || c=='u') {
				count++;
			}
			
		}
		System.out.println(count);
	}
*/
}
}