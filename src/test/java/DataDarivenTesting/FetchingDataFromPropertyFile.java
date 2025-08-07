package DataDarivenTesting;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class FetchingDataFromPropertyFile {

	public static void main(String[] args) throws IOException {
		// TODO Auto-generated method stub

		//convert phisical file to java object
		FileInputStream fis = new FileInputStream("./data.properties");
		
		//create an object of propertifile
		Properties p = new Properties();
		
		//load the properties
		p.load(fis);
		
		//fetch the data from properties file
		String data1 = p.getProperty("browser");
		String data2=p.getProperty("url");
		String data3=p.getProperty("un");
		String data4=p.getProperty("pswd");
		String data5=p.getProperty("timeouts");
		//print the data
		System.out.println(data1);
		System.out.println(data2);
		System.out.println(data3);
		System.out.println(data4);
		System.out.println(data5);
		
	}

}
