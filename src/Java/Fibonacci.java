package Java;

public class Fibonacci {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		int first = 0;     // 0 1 1 2
		int second =1;
		int third;
		for(int i=1; i<=10;i++) {
			third = first+second;
			System.out.println(first);
			first= second;
			second=third;
			
		}
	//	System.out.println(third);
	}

}
