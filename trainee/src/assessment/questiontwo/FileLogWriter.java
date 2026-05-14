package assessment.questiontwo;

import java.io.BufferedWriter;
import java.io.FileWriter;

public class FileLogWriter implements LogWriter{

	@Override
	public void writeLog(String msg) throws LogWriterException{
		try(BufferedWriter bw=new BufferedWriter(new FileWriter("data/Logger.txt",true)) ){
			bw.write(msg);
		}catch(Exception e) {
			throw new LogWriterException("Writer Exception");
		}
		
	}

}
