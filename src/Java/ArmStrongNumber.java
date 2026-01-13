package Java;

public class ArmStrongNumber {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
 
		//sum of cube of digit of given number  153 //1+75+27= 153
		
		int num =153;
		int remainder = 0;
		int original =num;
		int result=0;
		
		
		while(num>0) {
			remainder =num%10;
			result =result +(remainder*remainder*remainder);
			num =num/10;
		}
		
		if(original==result) {
			System.out.println("Given number "+result+" is an armstrong");
		}else {
			System.out.println("Given number "+result+" is not an armstrong");
		}
		
	}

}
