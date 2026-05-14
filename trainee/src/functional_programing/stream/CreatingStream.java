package functional_programing.stream;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.util.Arrays;
import java.util.List;
import java.util.stream.DoubleStream;
import java.util.stream.IntStream;
import java.util.stream.Stream;

public class CreatingStream {
	public static void main(String[] args) throws FileNotFoundException {
		//most Common method
		List<String> names=List.of("Kamal","Ganesh","Vicky");
		
//		FileInputStream fis=new FileInputStream("scr/data/notes.txt");
//		Stream<String> file=fis.fileStream();
		
		Stream<String> stream1=names.stream();
		Stream<String> parallel=names.parallelStream();
		
		String[] arr= {"Rajesh","Babu","Jagan"};
		Stream<String> stream2=Arrays.stream(arr);
		
		int[] arr2= {1,2,3};
		IntStream intStream=Arrays.stream(arr2);
		
		double[] arr3= {1.0,2.0,3.0};
		DoubleStream doubleStream=Arrays.stream(arr3);
		
		Stream<Integer> stream3=Stream.of(1,2,3,4,5);
		
		Stream<String> stream4=Stream.empty();
		
		Stream.Builder<String> builder=Stream.builder();
		builder.add("a");
		builder.add("b");
		builder.add("c");
		builder.add("z").add("d").build();
		
		
		Stream<Integer> stream5=Stream.iterate(1, n->n+1).limit(8);
		
		Stream<Double> stream6=Stream.generate(Math::random).limit(8);
		
	}

}
