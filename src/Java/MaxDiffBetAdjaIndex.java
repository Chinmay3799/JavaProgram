package Java;

public class MaxDiffBetAdjaIndex {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		int [] a= {1,4,7,8,9,0,4,76};
		int maxdif=0;
		for(int i= 0;i<a.length-1;i++) {
		int res =	a[i+1]-a[i];
		if(res>maxdif) {
			maxdif=res;
		}
		}
		System.out.println(maxdif);
	}

}
