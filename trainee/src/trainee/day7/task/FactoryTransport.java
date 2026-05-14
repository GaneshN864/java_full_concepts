package trainee.day7.task;

public class FactoryTransport {
	static FactoryTransport fr=new FactoryTransport();
	
	public static FactoryTransport getInstance() {
		return fr;
	}
	 private FactoryTransport() {}
	public static Transport getTransport(String str) {
		if(str.equalsIgnoreCase("truck")) {
			return new Truck();
		}else if(str.equalsIgnoreCase("Ship")) {
			return new Ship();
		}else if(str.equalsIgnoreCase("aircargo")) {
			return new AirCargo();
		}
		return null;
	}

}
