package trainee.exercise10;

import java.io.File;
import java.util.Arrays;

public class ReportChecker {
	public static void main(String[] args) {
		File file = new File("reports");
		if (!file.isDirectory()) {
			file.mkdir();
		}
		File[] listFiles = file.listFiles();

		for (File f : listFiles) {
			if (f.getName().contains(".txt")) {
				System.out.println("File name: " + f.getName());
				System.out.println("File Size: " + f.length()+" Byte");
				System.out.println("File Absolute Path: " + f.getAbsolutePath());
				System.out.println("File Can Read :"+file.canRead() +"     File Can Write: "+file.canWrite());
				System.out.println(".............................................................");
			}
		}
	}

}
