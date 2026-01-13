package Java;

public class PalindromeNumber {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		int a=123130;
	/*	int finalnumber =0;
		while(a>0) {
		 finalnumber= finalnumber*10+ a%10;
		 a=a/10;
		}
		System.out.println(finalnumber);
		*/
		
		StringBuffer sb =new StringBuffer(String.valueOf(a));
		StringBuffer num = sb.reverse();
		System.out.println(num);
	}

}
