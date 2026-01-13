package Java;

import java.util.*;


public class a2b3c1 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		String s ="aabbbc";
		
		HashMap<Character,Integer> map = new LinkedHashMap<>();
		
		char [] ch =s.toCharArray();
		for(char c :ch) {
			if(!map.containsKey(c)) {
				map.put(c, 1);
				
			}else {
				map.put(c,map.get(c)+1);
			}
			
		}
		for(Character key: map.keySet()) {
			System.out.print(key+""+map.get(key));
		}
	}

}
