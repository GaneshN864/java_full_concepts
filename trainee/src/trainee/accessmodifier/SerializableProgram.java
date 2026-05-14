package trainee.accessmodifier;
import java.io.*;

public class SerializableProgram implements Serializable  {
	/**
	 * 
	 */
	private static final long serialVersionUID = 1232343456789456781L;
	String username="vicky";
	transient String password="vicky@123";

	
	public static void main(String[] args) {
		SerializableProgram sp=new SerializableProgram();
		try(ObjectOutputStream out=new ObjectOutputStream(new FileOutputStream("user.txt"))){
			out.writeObject(sp);
			System.out.println("object serializable sucessfully");
		}
		catch(Exception e)
		{
			e.printStackTrace();
		}
		sp=null;
		try(ObjectInputStream in=new ObjectInputStream(new FileInputStream("user.txt"))){
			sp=(SerializableProgram) in.readObject();
			System.out.println("object deserializable sucessfully");
			System.out.println("username "+sp.username);
			System.out.println("password "+sp.password);
			
		}
		catch(Exception e)
		{
			e.printStackTrace();
		}
	}

}
