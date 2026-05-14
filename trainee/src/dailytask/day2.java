package dailytask;

import java.util.Arrays;

public class day2 {
	public static void main(String[] args) {
		int num[]= {1,2,3,0,0,0},num2[]= {2,5,6};
		int m=3,n=3;
		for(int i=m;i<num.length;i++) {
			num[i]=num2[i-m];
		}
		for(int i=0;i<num.length;i++) {
			for(int j=i+1;j<num.length;j++) {
				if(num[i]>num[j]) {
					int temp=num[i];
					num[i]=num[j];
					num[j]=temp;
				}
			}
		}
		System.out.println(Arrays.toString(num));
	}

}
