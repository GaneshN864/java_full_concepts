package trainee.thread;

class Email {
	private String message;
	private boolean isMessageAvailable = false;

	public synchronized void composeMessage(String msg) {
		message = msg;
		isMessageAvailable = true;

		System.out.println("Writer: Message written!");
		notify();
	}

	public synchronized void readMessage() throws InterruptedException {
		while (!isMessageAvailable) {
			System.out.println("Reader: Waiting for the message to be ready....");
			wait();
		}
		System.out.println("Reader: Message received0: " + message);
	}



public synchronized void readMessage1() throws InterruptedException {
	while (!isMessageAvailable) {
		System.out.println("Reader: Waiting for the message to be ready....");
		wait();
	}
	System.out.println("Reader: Message received from reader1: " + message);
}
}

class WriterThread extends Thread {
	Email mail;

	public WriterThread(Email mail) {
		this.mail = mail;
	}

	@Override
	public void run() {
//		try {
//			Thread.sleep(3000);
//
//		} catch (InterruptedException e) {
//
//		}
		mail.composeMessage("This is the content of the email !");
	}
}

class ReaderThread extends Thread {
	Email mail;

	public ReaderThread(Email mail) {
		this.mail = mail;
	}

	@Override
	public void run() {
		try {
			mail.readMessage();
		} catch (InterruptedException e) {
		}
	}

}
class ReaderThread1 extends Thread {
	Email mail;

	public ReaderThread1(Email mail) {
		this.mail = mail;
	}

	@Override
	public void run() {
		try {
			mail.readMessage1();
		} catch (InterruptedException e) {
		}
	}

}

public class WaitAndNotify {
	public static void main(String[] args) throws InterruptedException {
		Email mail = new Email();

		ReaderThread reader1 = new ReaderThread(mail);
		ReaderThread1 reader2=new ReaderThread1(mail);
		WriterThread writer = new WriterThread(mail);
		reader1.start();
		reader2.start();
		writer.start();

	}
}
