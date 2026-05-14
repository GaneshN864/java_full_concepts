package trainee.day8.task;

public class ConfigManager {
	private String dbUrl,port,environment;
	private static ConfigManager cm;
	
	public ConfigManager(String dbUrl, String port, String environment) {
		this.dbUrl = dbUrl;
		this.port = port;
		this.environment = environment;
	}

	public static ConfigManager getInstance(String dbUrl, String port, String environment) {
		if(cm==null) {
			cm=new ConfigManager(dbUrl, port, environment);
			return cm;
		}
		return cm;
		
	}
	
}
