package trainee.day8.task;

import java.util.ArrayList;
import java.util.List;

public class Library {
	private String libraryName;
	private List<Books> booksList;

	public Library(String libraryName) {
		this.libraryName = libraryName;
	}

	public Library(String libraryName, String bookname, double price) {
		this.libraryName = libraryName;
		addBooks(new Books(bookname,price));
	}

	private void addBooks(Books b) {
		if(booksList==null) {
			booksList=new ArrayList<Books>();
		}
		booksList.add(b);
	}
	public void addBooks(String bookName,double Price) {
		if(booksList==null) {
			booksList=new ArrayList<Books>();
		}
		addBooks(new Books(bookName,Price));
	}
	public void display() {
		System.out.println("Library Name:"+libraryName);
		System.out.println("Books: ");
		if(booksList==null) {
			System.out.println("no book are in the library.sorry");
		}else {
			for (Books books : booksList) {
				System.out.println(books);
			}
		}
	}
}
