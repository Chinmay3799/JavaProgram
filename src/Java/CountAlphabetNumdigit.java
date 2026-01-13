package Java;

public class CountAlphabetNumdigit {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		  String input = "Hello123!";

	        int alphabetCount = 0;
	        int digitCount = 0;
	        int specialCharCount = 0;
	        
	        for(char c:input.toCharArray()) {
	        	if(Character.isLetter(c)) {
	        		alphabetCount++;
	        	}
	        	else if(Character.isDigit(c)) {
	        		digitCount++;
	        	}
	        	else {
	        		specialCharCount++;
	        	}
	        }
	        System.out.println("Alphabets: " + alphabetCount);
	        System.out.println("Digits: " + digitCount);
	        System.out.println("Special Characters: " + specialCharCount);
	}

}
