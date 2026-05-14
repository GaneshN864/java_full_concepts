package trainee;

import java.math.BigDecimal;
import java.math.RoundingMode;

public class DataOverflowAndUnderflow {

	public static void main(String[] args) {
	
		byte b=-128;
		b-=5;
		System.out.println(b);
		b=127;
		b+=1;
		System.out.println(b);
		
		
		
		float num=3f*0.3f;
		System.out.println(num);
		
		BigDecimal big1=new BigDecimal(4.35);
		BigDecimal big2=new BigDecimal(100);
		System.out.println(big1.multiply(big2).setScale(1,RoundingMode.HALF_UP));

	}

}
