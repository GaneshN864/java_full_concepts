package trainee.day3.task;

public class ArraysTempurature {
	public static void main(String[] args) {
		float[] temp= {22.5f,30.8f,29.56f,27.2f,30f,25.0f,27.66f};
		int i=1;
		float count=0;
		for(float a:temp) {
			System.out.println(String.format("Day%d %.2f C",i,a));
			i++;
			count+=a;
		}
		System.out.println("Average tempurature: "+(count/7) +" C");
	}

}
