package Java;

import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;

public class LargestSubstring {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		/*
		 * 4:-Print largest substring from given String having unique Character with count
Input:- "Automationusingseleniumwebdriver"
Output:- [n, i, u, m, w, e, b, d, r]
Count 9
		 */
		String s ="Automationusingseleniumwebdriver";
		
		String longestsubstring = null;
		int longestsubstringlenght = 0;
       
		
		Map<Character,Integer> map = new LinkedHashMap <Character,Integer>();
		 char [] arr = s.toLowerCase().toCharArray();
   for(int i=0;i<arr.length;i++) {
			char ch= arr[i];
			if(map.containsKey(ch)) {
				i = map.get(ch);
				map.clear();
				
			}
			else  {
				map.put(ch,i );
			}
			
			 if(map.size()>longestsubstringlenght) {
				   longestsubstringlenght= map.size();
				   longestsubstring = map.keySet().toString();	   
			
		}
  
   }
   System.out.println(longestsubstring);
   System.out.println(longestsubstringlenght);
   
  
   
		
	}

}
