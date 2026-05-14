package com.Collection.Properties;

import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Properties;

public class PropertyFile {
public static void main(String[] args) {
	try {
		Properties props = new Properties();
		//1.Load properties from file
		FileReader fr = new FileReader("MyFolder/app.properties");
		props.load(fr);
		fr.close();
		
		//2.Read properties
		System.out.println("App Name: "+props.getProperty("app.name"));
		
		
		//3.Modify some property values
		props.setProperty("app.version", "1.2");
		System.out.println("App Name: "+props.getProperty("app.version"));
		
		//4.save back to file
//		FileWriter fw = new FileWriter("MyFolder/app.properties");
//		props.store(fw,"");
//		fw.flush();
//		fw.close();
		
		System.out.println("\nProperties updated and saved to app_updated.properties");
		
	}catch(FileNotFoundException e) {
		
	} catch (IOException e) {
		
		e.printStackTrace();
	}
}
}
