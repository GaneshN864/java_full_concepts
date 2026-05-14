package trainee.builerpattern;

public class Person {
	private String nameString;
	private String emailString;
	private int age;
	private String cityString;
	public Person(Builder b) {
		this.nameString = b.nameString;
		this.emailString = b.emailString;
		this.age = b.age;
		this.cityString = b.cityString;
	}
	
	public static class Builder{
		private String nameString;
		private String emailString;
		private int age;
		private String cityString;
		
		public Builder(String nameString, String emailString) {
			this.nameString = nameString;
			this.emailString = emailString;
		}


		public Builder setAge(int age) {
			this.age = age;
			return this;
		}

		public Builder setCityString(String cityString) {
			this.cityString = cityString;
			return this;
		}
		
		public Person build() {
			return new Person(this);
		}
		
	}

	@Override
	public String toString() {
		return "Person [nameString=" + nameString + ", emailString=" + emailString + ", age=" + age + ", cityString="
				+ cityString + "]";
	}
	
	

}
