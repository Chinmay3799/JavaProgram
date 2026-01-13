package Java;

public class ReverseEveryWord {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		String s= "we are human";
		
		String [] arr = s.split(" ");
		String finalres= "";
		for(String x : arr) {
			String res = "";
			for(int i=x.length()-1;i>=0;i--) {
				 res = res+ x.charAt(i);
			}
			finalres = finalres + res+" ";
		}
		System.out.println(finalres);
	}

}
