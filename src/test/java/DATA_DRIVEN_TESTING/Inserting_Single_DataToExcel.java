package DATA_DRIVEN_TESTING;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class Inserting_Single_DataToExcel {

	public static void main(String[] args) throws Throwable {
	
		                       FileInputStream file = new FileInputStream("./src/test/resources/job.xlsx");
		                       
		                                Workbook book = WorkbookFactory.create(file);
		                                
		                                Sheet sheet = book.getSheet("Sheet1");
		                                
		                               Row row = sheet.createRow(1);
		                               Cell cell = row.createCell(0);
		                               
		                               cell.setCellValue("25/09/25");
		                               
		                FileOutputStream output = new FileOutputStream("./src/test/resources/job.xlsx");
		                book.write(output);
		                book.close();
		                               
		                               
	}

}
