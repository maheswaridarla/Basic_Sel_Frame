package DataDarivenTesting;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.util.Properties;

public class WriteBackDataToPropertifile {

	public static void main(String[] args) throws Exception {
		

		//convert phisical file to java object
		//step 1:convert physical property file into java object
				FileInputStream fis=new FileInputStream("./data.properties");
				
				//step 2:create object for properties
				Properties p= new Properties();
				
				//step 3: load the prop object from java object
			     p.load(fis);
				
			    //writeback data to propertifile
			     p.put("subject", "selenium");
			     
			    //convert java obj to phisical
			     FileOutputStream fos = new FileOutputStream("./data.properties");
			     
			     p.store(fos,"updated subject");
			     
			     
		
		
		
		
		
		
		
		
	}

}
