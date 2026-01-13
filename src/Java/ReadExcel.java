package Java;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.ss.usermodel.CellType;
import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.testng.annotations.Test;
import org.testng.annotations.DataProvider;
public class ReadExcel {

	@Test(dataProvider="testdata")
	public static void Test(String username , String Password,String number) {
		// TODO Auto-generated method stub

		System.out.println(username + " "+Password+" "+ number);
		
	}
	@DataProvider(name="testdata")
	static Object[][] testing() throws IOException {
		File file = new File(System.getProperty("user.dir")+"/target/emp.xlsx");
		
		FileInputStream fis = new FileInputStream(file);
		
		XSSFWorkbook wb = new XSSFWorkbook(fis);
		XSSFSheet sh= wb.getSheetAt(0);
		
		int rows = sh.getLastRowNum();
		int col = sh.getRow(0).getLastCellNum();
		
		Object data [] [] = new Object[rows+1][col];
		for(int r=0;r<=rows;r++) {
			
			XSSFRow row= sh.getRow(r);
			if(row==null)continue;
			for(int c=0;c<col;c++) {
				
				XSSFCell cell = row.getCell(c);
				
				if(cell== null) {
					data[r][c] = "";
					continue;
				}
				CellType celltype = cell.getCellType();
				
				switch(celltype) {
				
				case STRING:
					data[r][c] = cell.getStringCellValue();
					break;
					
				case NUMERIC:
					data[r][c] = String.valueOf(cell.getNumericCellValue());
					break;
				
				}
			}
				}
		
		wb.close();
		fis.close();
		return data;
	}

}
