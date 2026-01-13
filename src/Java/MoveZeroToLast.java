package Java;

import java.util.Arrays;

public class MoveZeroToLast {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		int [] n = {0,2,1,0,5,0,5};      // to add 0 at last start position fro 0 index
		
		int insertPosition = 0;
		
		for(int i=0;i<n.length;i++) {
			if(n[i]!=0) {
				n[insertPosition] =n[i];
				insertPosition++;
			}
		}
		for(int i=insertPosition;i<n.length;i++) {
			n[i]=0;
		}
		
		System.out.println(Arrays.toString(n));

	}
	

}
