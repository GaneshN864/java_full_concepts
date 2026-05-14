package trainee.file;

import java.io.File;
import java.text.SimpleDateFormat;
import java.util.Date;

public class FileClass {
	public static void main(String[] args) {
		File file = new File("src/data/new.txt");

		System.out.println("==== file Information ====");
		System.out.println("Name :" + file.getName());
		System.out.println("Absolute Path: " + file.getAbsolutePath());

		System.out.println("Isfile: " + file.isFile());
		System.out.println("Is Directory " + file.isDirectory());

		System.out.println("Length " + file.length() + "Byte");

		long lastModification = file.lastModified();
		String readableData = new SimpleDateFormat("dd/MM/yyyy hh:mm:ss").format(new Date(lastModification));
		System.out.println("Last Modification" + readableData);
	}

}
