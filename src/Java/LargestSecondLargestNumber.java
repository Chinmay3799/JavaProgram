package Java;

public class LargestSecondLargestNumber {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		int [] a= {2,5,7,28,42,5,6,9,0};
		
		int largest =a[0];
		int secondlargest=a[0];
		for(int i=1;i<a.length;i++) {
			if(a[i]>largest) {
				secondlargest=largest;
				largest = a[i];
			}else if(a[i]>secondlargest && a[i]!=largest) {
				secondlargest= a[i];
			}
		}
		System.out.println(largest);
		System.out.println(secondlargest);
	}

}
