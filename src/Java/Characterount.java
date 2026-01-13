package Java;

import java.util.HashMap;
import java.util.Map;

public class Characterount {

	public static void main(String[] args) {
			// TODO Auto-generated method stub
			
			//1.Find the count of characters from the given string and display the count using Collection
		//	input:-“Automation”
			
			String s ="Automation";
			
			char [] arr = s.toCharArray();
			
			Map<Character,Integer> map = new HashMap <Character,Integer>();
			
			
			for(char x: arr) {
				if(!(String.valueOf(x).isBlank())) {
				if(!map.containsKey(x)) {
					map.put(x, 1);
				}
				else if(map.containsKey(x)) {
					map.put(x,map.get(x)+1);
				}
				}
			}
			for(Character z: map.keySet()) {
				if(map.get(z)>1) {
				System.out.println("Character "+z +" Occurs "+ map.get(z)+ "times");
			}
		}

	}
}
