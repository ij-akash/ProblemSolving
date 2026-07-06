package problem_solving;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.FutureTask;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.function.Supplier;
import java.util.stream.Stream;

public class FunctionalInterface {

	public static void main(String[] args) {
		
		List<Integer> list = Arrays.asList(1,2,3,4,5,6) ;
		Predicate<Integer> isEven = (n) -> n%2==0;
		Predicate<Integer> isGreater = (n) -> n>5;
		Predicate<Integer> validate = isEven.and(isGreater);
		System.out.println("Is even : " + isEven.test(6));
		list.stream().filter(validate).forEach(System.out::println);
		
		List<String> stringList = List.of("Akash", "Infant", "Jero");
		Predicate<String> startsWith = (n) -> n.startsWith("A");
		Predicate<String> checkLength = (n) -> n.length()>=4 && n.length()<=5;
		Predicate<String> validateBoth = startsWith.or(checkLength);
		System.out.println("Is valid string : " + validateBoth.test("kjdhfkjnk"));
		System.out.print("Name startes with 'A' : ");
		stringList.stream().filter(validateBoth).forEach(n-> System.out.print(n + " "));
		

		Function<Integer, Integer> addNumber = n -> n+50;
		System.out.println("value : " + addNumber.apply(50));
		list.stream().map(addNumber).filter(validate).forEach(System.out::println);
		
		list.stream().map((n)-> n+"s").forEach(System.out::println);
		System.out.println("list : " + list);
		
		Consumer<String> consumer = n -> System.out.println(n + " is back!");
		consumer.accept("IJ Akash");
		stringList.stream().forEach(consumer);
		
		Supplier<Double> supplier = () -> Math.random();
		System.out.println("Supplier vale : " + supplier.get());
		Stream.generate(supplier).map(n->n*100).limit(2).forEach(System.out::println);
		
		Runnable run1 = () -> System.out.print("its here");
		run1.run();
		Thread task = new Thread(run1);
		task.start();
		
		Callable<Integer> call1 = ()-> 250;
		try {
			System.out.print("Callable : " + call1.call());
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		Employee e1 = new Employee(1,"infant",10000, "cse", 25);
		Employee e2 = new Employee(2,"jjero",20000, "it", 30);
		Employee e3 = new Employee(3,"akash",30000 , "it" , 35);
		Employee e4 = new Employee(4,"akash",40000 , "cse" , 45);
		Employee e5 = new Employee(1,"infant",10000, "it" , 50);
		Employee e6 = new Employee(2,"infant",10000, "it" , 55);
		
		List<Employee> userlist = new ArrayList<Employee>();
		userlist.add(e1);
		userlist.add(e2);
		userlist.add(e3);
		userlist.add(e4);
		userlist.add(e5);
		userlist.add(e6);
		
//		System.out.println(userlist);
//		Collections.sort(userlist);
//		System.out.println(userlist);
		userlist.sort((n,m)->{
			int i = Long.compare(n.getSalary(),m.getSalary());
			if(i==0) {
				int j = n.getName().compareTo(m.getName());
				if(j==0) {
					int k = m.getDepartment().compareTo(n.getDepartment());
					if(k==0) {
						return Integer.compare(n.getId(), m.getId());
					}
					return k;
				}
				return j;
			}
			return i;
		});
		System.out.println(userlist);
		userlist.stream()
		.sorted(Comparator.comparing(Employee::getName)
				.thenComparing(Employee::getId)
				.thenComparing(Employee::getSalary)
				.thenComparing(Comparator.comparing(Employee::getDepartment).reversed()))
		.forEach(System.out::println);
		
		System.out.println("Practice problem : ");
		userlist.stream()
		.filter(n->n.getDepartment().equals("it"))
		.filter(n->n.getSalary()>=20000)
		.filter(n->n.getAge()>30)
		.forEach(System.out::println);
		
		Function<Employee, String> uppercase = (n)->n.getName().toUpperCase();
		Function<String, String> trim = (n)->n.trim();
		Function<String, String> concat = (n)->n.concat("_done");
		Function<Employee, String> transform = uppercase.andThen(trim).andThen(concat);
		
		
		userlist.stream()
		.map((n)->n.getName().toUpperCase().trim().concat("_done"))
		.forEach(System.out::println);
		
		userlist.stream()
		.map(transform)
		.forEach(System.out::println);
		
		Product p1 = new Product("shoe", 1000l, 8);
		Product p2 = new Product("shirt", 2000l, 9);
		Product p3 = new Product("pant", 4000l, 9);
		Product p4 = new Product("shoe", 2000l, 8);
		Product p5 = new Product("shirt", 3000l, 7);
		Product p6 = new Product("pant", 4000l, 6);
		
		List<Product> productList = List.of(p1,p2,p3,p4,p5,p6);
		
		productList.stream()
		.sorted(Comparator.comparing(Product::getName)
				.thenComparing(Comparator.comparing(Product::getPrice).reversed())
				.thenComparing(Comparator.comparing(Product::getRating).reversed()))
				.forEach(System.out::println);
		
		Student s1= new Student("infant", 480, 15);
		Student s2= new Student("jero", 500, 10);
		Student s3= new Student("akash", 1133, 18);
		Student s4= new Student("infant", 490, 15);
		Student s5= new Student("jero", 200, 10);
		Student s6= new Student("ijakash", 1133, 20);
		
		List<Student> studentList = List.of(s1,s2,s3,s4,s5,s6);
		studentList.stream()
		.filter(n->n.getMark()>250)
		.map(s-> {
			String name="";
			if(s.getMark()>500) {
				name = s.getName().concat(" Grade - A");
			}else {
				name = s.getName().concat(" Grade - B");
			}
			return new Student(name,s.getMark(),s.getAge());
		})
		.sorted(Comparator.comparingInt(Student::getMark).reversed()
				.thenComparing(Comparator.comparingInt(Student::getAge).reversed()))
		.forEach(System.out::println);
		
		Transaction t1= new Transaction(1,60000,"debit");
		Transaction t2= new Transaction(2,40000,"debit");
		Transaction t3= new Transaction(4,20000,"credit");
		Transaction t4= new Transaction(6,50000,"credit");
		Transaction t5= new Transaction(8,10000,"debit");
		
		List<Transaction> transactionList = List.of(t1,t2,t3,t4,t5);
		
		transactionList.stream()
		.filter(n->n.getAmount()>20000 && n.getType().equals("debit"))
		.sorted((n,m)->Double.compare(m.getAmount(), n.getAmount()))
		.map(n-> "TransactionId : " + n.getId() + " , Amount : "+ n.getAmount())
		.forEach(System.out::println);
	}
	
	

}


