package DataProviders;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class FetchingDtaFromExcel {

	public static void main(String[] args) throws IOException {
		// TODO Auto-generated method stub


        //convert physical file into java object 
		FileInputStream fis=new FileInputStream("./src/test/resources/products.xlsx");
		
		//fetch the work book
		    Workbook wb = WorkbookFactory.create(fis);
		    
		//fetch the sheet
		  Sheet sh = wb.getSheet("products");
		  
		  //fetch the row
		  Row r = sh.getRow(1);
		  
		  //fetch the cell
		  Cell c = r.getCell(1);
		  
		 
		  
		 //fetch the data
		String name = c.getStringCellValue();
		   System.out.println(name);
		  
		//fetch  the  data
		  double d= c.getNumericCellValue();
		   System.out.println(d);
		  
		 
		  
		  //close the workbook
		   wb.close();
		
		
		
		
		
	}

}


