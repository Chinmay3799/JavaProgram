package Java;

import java.util.Arrays;

public class MoveZeroToBeginning {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		int [] n = {0,2,1,0,5,0,5};      // to add 0 at last start position fro 0 index
		
		int insertPosition = n.length-1;
		
		for(int i=n.length-1;i>=0;i--) {
			if(n[i]!=0) {
				n[insertPosition] =n[i];
				insertPosition--;
			}
		}
		
	//	while(insertPosition>n.length) {
	//		n[insertPosition++]=0;
	//	}
		for(int i=0;i<=insertPosition;i++) {
			n[i]=0;
		}
		
		System.out.println(Arrays.toString(n));

	}

}
