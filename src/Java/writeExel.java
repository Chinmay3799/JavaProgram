package Java;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class writeExel {

	public static void main(String[] args) throws IOException {
		
		XSSFWorkbook wb = new XSSFWorkbook();
		
		XSSFSheet sh = wb.createSheet("Test");
		
		Object [] [] data = {{"name","Number"},{"rock",1}};
		
		int rows = data.length;
		int col = data[0].length;
		
		for(int r=0;r<rows;r++) {
			
			XSSFRow row = sh.createRow(r);
			
			for(int c=0;c<col;c++) {
				
				XSSFCell cell = row.createCell(c);
				
				Object celldata = data [r][c];
				
				if(celldata instanceof String) {
					cell.setCellValue((String)celldata);
				}
				else if(celldata instanceof Integer) {
					cell.setCellValue((Integer)celldata);
				}
			}
		}
		
		File file = new File(System.getProperty("user.dir")+"\\target\\tester.xlsx");
		
		FileOutputStream fos = new FileOutputStream(file);
		
		wb.write(fos);
		
		wb.close();

}
}