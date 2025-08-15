package com.crm.vtiger.genericutility;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Properties;

/**
 * 
 * @author Harsh
 * */


public class FileUtility {
	
	/**
	 * This Methods will read data from property file and return value to the caller
	 * @param Key
	 * @return value
	 * @throws IOException
     */
	
	public String getDataFromProperty(String key) throws IOException {
		FileInputStream fis=new FileInputStream("./src/test/resources/TestData/commondata.properties");
		Properties prop=new Properties();
		prop.load(fis);
		
		return prop.getProperty(key);
				
		
	}

}
