package DATA_DRIVEN_TESTING;

import java.io.FileInputStream;
import java.io.FileNotFoundException;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class Fetching_single_data_from_excel {

	public static void main(String[] args) throws Throwable {
	
		                    FileInputStream file = new FileInputStream("./src/test/resources/job.xlsx");
		                    
		                    Workbook book = WorkbookFactory.create(file);
		                    
		                   Sheet sheet = book.getSheet("Sheet1");
		                   
		                   Row row = sheet.getRow(0);
		                   
		                   Cell cell = row.getCell(0);
		                   
		                  String ExcelData = cell.getStringCellValue();
		                  System.out.println(ExcelData);
		                            

	}

}
