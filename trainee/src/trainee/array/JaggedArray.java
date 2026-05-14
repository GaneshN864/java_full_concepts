package trainee.array;

public class JaggedArray {
	public static void main(String[] args) {
		int[][] jagged = new int[3][];
		jagged[0]=new int[2];
		jagged[1]=new int[1];
		jagged[2]=new int[3];
		
		jagged[0][2]= 2;
		

		int[][] a= {{1,2,3,4},{34,46}};
		System.out.println(a[0].length);
		
		
	}

}
