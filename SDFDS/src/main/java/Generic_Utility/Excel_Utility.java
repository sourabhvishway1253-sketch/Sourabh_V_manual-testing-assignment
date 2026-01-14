package Generic_Utility;

import java.io.FileInputStream;
import java.io.FileNotFoundException;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.DataFormatter;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class Excel_Utility {

	public String getExcelData(String Sheetname,int rownum,int cellnum) throws Throwable
	{
		            FileInputStream file = new FileInputStream("./src/test/resources/Mineflare.xlsx");
		            
		                     Workbook book = WorkbookFactory.create(file);
		                     
		                                Sheet sheet = book.getSheet(Sheetname);
		                                
		                                Row row = sheet.getRow(rownum);
		                                Cell cell = row.getCell(cellnum);
		                                
		                               String Exceldata = cell.getStringCellValue();
									     return Exceldata;
					
	}
	
	public String getExcelData_Using_DataFormatter(String Sheetname,int rownum,int cellnum) throws Throwable
	{
		
		  FileInputStream file1 = new FileInputStream("./src/test/resources/Mineflare.xlsx");
          
          Workbook book1 = WorkbookFactory.create(file1);
          
                     Sheet sheet = book1.getSheet(Sheetname);
                     
                     Row row = sheet.getRow(rownum);
                     Cell cell1 = row.getCell(cellnum);
                     
                   DataFormatter format = new DataFormatter();
                        String Exceldata = format.formatCellValue(cell1);
                  
					     return Exceldata;
					     
	             
	}
	
	  public Object[][]getDataProvider(String sheetname) throws Throwable
      {
		  
		           FileInputStream file2 = new FileInputStream("./src/test/resources/Mineflare.xlsx");
		                             Workbook book = WorkbookFactory.create(file2);
		                             Sheet sheet = book.getSheet("DataProvider");
		                         int lastrow = sheet.getLastRowNum();
		                    int lastcell = sheet.getRow(0).getLastCellNum();
		                    
		                    Object[][]objarr=new Object[lastrow][lastcell];
		                    
		                    for (int i = 0; i <lastrow; i++) {
		                    	for (int j = 0; j < lastcell; j++) {
		                    		
		                    		objarr[i][j]=sheet.getRow(i).getCell(j).toString();
								}
								
							}
		                    
		                         return objarr;
   	   
      }

}
