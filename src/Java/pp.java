package Java;

import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;

public class pp {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
 		String s = "I got fiftine LPA LPA package in infosys";
		
		HashMap <String, Integer> map = new LinkedHashMap<>();
		
		String [] st = s.split(" ");
		
		for(int i=0; i < st.length ;i++) {
			if(!map.containsKey(st[i])) {
				map.put(st[i], 1);
			}else {
				map.put(st[i], map.get(st[i]+1));
			}
		}
		
		for(String key: map.keySet()) {
			System.out.println(key+" occured "+map.get(key)+" times.");
		}
		 
	}	

}
