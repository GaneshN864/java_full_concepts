package trainee.day8.task;


public class AppSetting {
	private String theme;
	private float fontSize;
	private String language;
//	private static AppSetting appSetting;
	
	private AppSetting(Builder builder) {
		this.fontSize=builder.fontSize;
		this.theme=builder.theme;
		this.language=builder.language;
	}
	
	
	
	public String getTheme() {
		return theme;
	}

	public float getFontSize() {
		return fontSize;
	}

	public String getLanguage() {
		return language;
	}

	public void setTheme(String theme) {
		this.theme = theme;
	}

	public void setFontSize(float fontSize) {
		this.fontSize = fontSize;
	}

	public void setLanguage(String language) {
		this.language = language;
	}



	static class Builder{
		private String theme;
		private float fontSize;
		private String language;
		private static AppSetting appSetting;
		public Builder theme(String theme) {
			this.theme=theme;
			return this;
		}
		public Builder fontSize(float fontSize) {
			this.fontSize=fontSize;
			return this;
		}
		public Builder language(String language) {
			this.language=language;
			return this;
		}
		
		public AppSetting build() {
			if(appSetting==null) {
			appSetting= new AppSetting(this);
			}
			return appSetting;
		}
	}

	@Override
	public String toString() {
		return "AppSetting [theme=" + theme + ", fontSize=" + fontSize + ", language=" + language + "]";
	}
	
}
