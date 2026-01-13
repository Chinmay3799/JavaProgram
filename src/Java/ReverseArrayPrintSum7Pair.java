package Java;

import java.util.Arrays;

public class ReverseArrayPrintSum7Pair {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int [] a = {1,2,3,4,5,6};
		
		int start =0;
		int end=a.length-1;
		
		while(start<end) {
			int temp= a[start];
			a[start]= a[end];
			a[end]=temp;
			start++;
			end--;
		}
System.out.println(Arrays.toString(a));

for(int i=0; i<a.length;i++) {
	for(int j=i+1;j<a.length;j++) {
		if(a[i]+a[j]==7) {
			System.out.println("("+a[i]+","+a[j]+")");
		}
	
}
	}

	}
}
