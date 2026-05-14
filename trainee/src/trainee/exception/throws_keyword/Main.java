package trainee.exception.throws_keyword;

import java.io.FileNotFoundException;
import java.io.FileReader;

public class Main {
	public static void main(String[] args) {
		loadFile();
	}
	static void loadFile() {
		try {
			FileReader reader=new FileReader("Data.txt");
		}catch(FileNotFoundException e) {
			System.out.println("File Not Found");
		}
	}
}
