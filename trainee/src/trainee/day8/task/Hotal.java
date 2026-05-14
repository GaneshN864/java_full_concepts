package trainee.day8.task;

import java.util.ArrayList;
import java.util.List;

public class Hotal {
	
	private List<Room>rooms=new ArrayList<Room>();
	
	public Hotal() {}
	public Hotal(int roomNo) {
		addRooms(roomNo);
	}
	public void addRooms(int roomNo) {
		rooms.add(new Room(roomNo));
	}
	
	@Override
	public String toString() {
		return "Hotal [rooms=" + rooms + "]";
	}
	
}
