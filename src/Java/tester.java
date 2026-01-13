package Java;

import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;

public class tester extends test {


	public static void main(String[] args) {
	  int rows = 4; // Define the number of rows in the triangle

	//  int num =1;
	        // Nested loop to print the triangle pattern
	        for (int i = 1; i <=rows ; i++) {
	            // Loop to print leading spaces
	         
	            // Loop to print '*' in each row
	            for (int j = i; j <= rows; j++) {
	                System.out.print(" ");
	              
	            }
	            for(int k=1;k<=(2*i-1);k++) {
	            	System.out.print("*");
	            }
	            
	            
	            // Move to the next line after printing each row
	            System.out.println();
	        }
	}
}
