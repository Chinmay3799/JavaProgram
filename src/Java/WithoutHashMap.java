package Java;

public class WithoutHashMap {

	static void printDuplicateChar(String s) {
		char [] ch = s.toCharArray();
		int count;
		for(int i=0;i<s.length();i++) {
			 count = 1;
			for(int j=i+1;j<s.length();j++) {
			
				if(ch[i]==ch[j] && ch[i]!=' ') {
					count++;
					ch[j]='0';
				}
			}
			
			if(ch[i]!='0') {
				System.out.print(ch[i] +""+count);
			}
		}
		
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		String s = "abbccc";
		printDuplicateChar(s);
	}

}
