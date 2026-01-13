package Java;

import java.util.Arrays;

public class DuplicateFromArray {
	
	static int removeDuplicate(String [] arr) {

		Arrays.sort(arr);
		int j= 0;
		for(int i =0;i<arr.length-1;i++) {
			if(arr[i]!=arr[i+1]) {
				arr[j++]=arr[i];	
			}
		}
		arr[j++]=arr[arr.length-1];
				
		return j;
	}

	public static void main(String[] args){
		
		String [] arr = {"banana","kela","apple","kela"};
		int newlen = removeDuplicate(arr);
		
		for(int i=0;i<newlen-1;i++) {
			System.out.println(arr[i]+" ");
		}
		
	}
}
