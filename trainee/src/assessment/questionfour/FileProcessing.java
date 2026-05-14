package assessment.questionfour;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

public class FileProcessing {
	public static void reader(String path) throws InvalidTranscriptFormatException{
		try(BufferedReader br=new BufferedReader(new FileReader(path))){
			String name=br.readLine();
			String nameArray[]=name.split(":");
			String mark=br.readLine();
			String Array[]=mark.split(":");
			String markArray[]=Array[1].split(",");
			if(!(markArray.length==5)) {
				throw new InvalidTranscriptFormatException("Mark is more than or less then 5");
			}
			int totalMark=0;
			for (String string : markArray) {
				totalMark+=Integer.valueOf(string);
			}
			try(BufferedWriter bw=new BufferedWriter(new FileWriter("transcripts/summary.txt",true))){
				bw.write("Name: "+nameArray[1]);
				bw.write("Total mark: "+totalMark);
			}catch(IOException e) {
				
			}
			
		}
		catch(IOException e) {
			System.out.println(e.getMessage());
			
		}
	}
	public static void main(String[] args) {
		try {
			for(int i=1;i<6;i++) {
				reader("transcripts/student"+i+".txt");
			}
		}catch(InvalidTranscriptFormatException e) {
			System.out.println(e.getMessage());
		}
	}

}
