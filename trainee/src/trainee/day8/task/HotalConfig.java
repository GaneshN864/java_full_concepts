package trainee.day8.task;

public class HotalConfig {
	private String hotalName;
	private String city;

	private static HotalConfig hotalConfig;

	private HotalConfig(String hotalName, String city) {
		this.hotalConfig = hotalConfig;
		this.city = city;
	}

	public static HotalConfig getConfig(String hotalName, String city) {
		if (hotalConfig == null) {
			hotalConfig = new HotalConfig(hotalName, city);
		}
		return hotalConfig;
	}

	public String getHotalName() {
		return hotalName;
	}

	public String getCity() {
		return city;
	}

	@Override
	public String toString() {
		return "HotalConfig [hotalName=" + hotalName + ", city=" + city + "]";
	}


	
}
