package assessment.questionone;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.util.Scanner;

public class User implements Serializable{
	/**
	 * 
	 */
	private static final long serialVersionUID = 4963565468852512874L;
	private String email;
	private String password;
	
	public static void main(String[] args)  {
		Scanner sc=new Scanner(System.in);
		User u1=new User();
		System.out.println("Enter your Email: ");
			u1.email=sc.nextLine();
		
		System.out.println("Enter your Password: ");
		u1.password=sc.nextLine();
		try {
			EmailValidator ev=new EmailValidator();
			ev.validation(u1.email);
			PasswordValidator pv=new PasswordValidator();
			pv.validation(u1.password);
			
			try(ObjectOutputStream oos=new ObjectOutputStream(new FileOutputStream("data/User.txt",true))){
				oos.writeObject(u1);
			}catch(IOException e) {
				System.out.println(e.getMessage());
			}
			
		}catch(Exception e) {
			System.out.println(e.getMessage());
		}
		
		
		try(ObjectInputStream ois=new ObjectInputStream(new FileInputStream("data/User.txt"))){
			User user=(User)ois.readObject();
			while(user!=null) {
				System.out.println(user);
				user=(User)ois.readObject();
			}
			
		}catch(Exception e) {
			System.out.println(e.getMessage());
		}
		
	}

	@Override
	public String toString() {
		return "User [email=" + email + ", password=" + password + "]";
	}

}
