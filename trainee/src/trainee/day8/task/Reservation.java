package trainee.day8.task;


public class Reservation {
	private String guestName;
	private String roomType;
	private int duration;
	private double totalCast;
	
	private Reservation(Builder build) {
		this.guestName =build.guestName;
		this.roomType = build.roomType;
		this.duration = build.duration;
	}
	
	static class Builder{
		private String guestName;
		private String roomType;
		private int duration;
		public Builder setGuestName(String guestName) {
			this.guestName = guestName;
			return this;
		}
		public Builder setRoomType(String roomType) {
			this.roomType = roomType;
			return this;
		}
		public Builder setDuration(int duration) {
			this.duration = duration;
			return this;
		}
		public Reservation build() {
			return new Reservation(this);
		}
		
	}

	@Override
	public String toString() {
		return "Reservation [guestName=" + guestName + ", roomType=" + roomType + ", duration=" + duration
				+ ", totalCast=" + totalCast + "]";
	}
	

}
