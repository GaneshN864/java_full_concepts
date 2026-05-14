package trainee.exercise10;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.util.Iterator;

public class ImageViewerLoader {
	public static void main(String[] args) {
		try (FileInputStream fileInputStream = new FileInputStream("src/data/profile_pin.bin")) {
			byte[] byteArray = fileInputStream.readAllBytes();
			System.out.println("Number of Bytes readed: " + byteArray.length);
			for (int i = 0; i < 10; i++) {
				System.out.print(Integer.toHexString(byteArray[i])+" ");
			}
		} catch (Exception e) {
			System.out.println("Exception occured");
		}
	}
}
