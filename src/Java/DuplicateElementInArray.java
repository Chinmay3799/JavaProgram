package Java;

import java.util.Arrays;

public class DuplicateElementInArray {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int [] a = {1,2,3,4,5,5,3,5,7,8,9,1};
		String [] arr = {"banana","kela","apple","kela"};
		foundDuplicatenumber(arr);
  
	}
	
	static void foundDuplicatenumber(String [] arr) 
	{
		Arrays.sort(arr);
		System.out.println(Arrays.toString(arr));
		for(int i =0 ; i<arr.length-1;i++) {
			if(arr[i]==arr[i+1]) {
				if(i==0 || arr[i]!=arr[i-1]) {
					System.out.println("duplicate="+arr[i]);
				}
			}
		}
		
	}

}
