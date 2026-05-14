package functional_programing.stream;

import java.util.List;

public class OrderMainFlatMap {
	public static void main(String[] args) {
		Order o1=new Order(List.of("oil","Dairy","biscuts"));
		Order o2=new Order(List.of("Shampoo","Soap"));
		
		o1.getProduct().stream().forEach(System.out::print);
		o2.getProduct().stream().forEach(System.out::print);
		
		List<Order> listOrder=List.of(new Order(List.of("oil","Dairy","biscuts")),new Order(List.of("Shampoo","Soap")));
		
		listOrder.stream().map(p->p.getProduct()).forEach(System.out::println);
		
		List<List<String>> ProductList=listOrder.stream().map(p->p.getProduct()).toList();
		
		System.out.println(ProductList);
		
		List<String> ProductList1=listOrder.stream().flatMap(p->p.getProduct().stream()).toList();
		System.out.println(ProductList1);
	}

}
