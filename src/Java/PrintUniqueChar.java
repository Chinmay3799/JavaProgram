package Java;

import java.security.KeyStore.Entry;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;

public class PrintUniqueChar {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

String s ="Automation";
		
char [] arr = s.toLowerCase().toCharArray();
		
          Set set = new LinkedHashSet();
          
          for(char x: arr) {
        	  set.add(x);
          }
          
          Iterator it =  set.iterator();
          
          while(it.hasNext()) {
        	  System.out.print(it.next());
          }
	}

}
