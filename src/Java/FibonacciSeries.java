package Java;

public class FibonacciSeries {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		// 0 1 1 2 3 5 8 13
		int first=0;
		int second=1;
		int third;
		int n =10;
		for(int i=1;i<=10;i++) {
		System.out.print(first+" ");	
			third = first+second;
			first = second;
			second = third;	
		}
	}

}
