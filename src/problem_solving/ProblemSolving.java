package problem_solving;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.function.Predicate;
import java.util.stream.Collectors;

public class ProblemSolving {

	public static void main(String[] args) {
		
		List<String> stringValue = new ArrayList<>(List.of("apple","mangio","banana"));
		
		Map<Integer, List<String>> mapValue = stringValue.stream().collect(Collectors.groupingBy(String::length));
		
		System.out.println(mapValue);
		
		Predicate<String> user = n -> n.contains("i");
		
		stringValue.stream().filter(user).forEach(System.out::println);
		
		Employee e1 = new Employee(1,"infant",1000, "cse", 25);
		Employee e2 = new Employee(2,"jjero",2000, "it", 30);
		Employee e3 = new Employee(3,"akash",3000 , "it" , 35);
		Employee e4 = new Employee(4,"akash",4000 , "cse" , 45);
		Employee e5 = new Employee(1,"infant",1000, "it" , 50);
		Employee e6 = new Employee(2,"infant",1000, "it" , 55);
		
		List<Employee> userlist = new ArrayList<Employee>();
		userlist.add(e1);
		userlist.add(e2);
		userlist.add(e3);
		userlist.add(e4);
		userlist.add(e5);
		
		userlist.stream().map(n -> {
	        n.setSalary(n.getSalary() + 500);
	        return n;
	    }).forEach(n -> System.out.println(n.getName() +" " +n.getSalary()));
		
		userlist.stream().collect(Collectors.groupingBy(n -> n.getName()))
		.entrySet().stream().filter(entry->entry.getValue().size()>1)
		.forEach(n -> n.getValue().forEach(emp->System.out.println(emp.getName() + " " + emp.getSalary())));
		
		userlist.stream().collect(Collectors.groupingBy(Employee::getDepartment,
				Collectors.collectingAndThen(Collectors.toList(), 
						n -> n.stream()
						.sorted(Comparator.comparing(Employee::getSalary).reversed())
								.limit(2)
								))).forEach((k,m)->{
									System.out.print(k);
									m.forEach(emp-> System.out.println(emp.getName() + " "+ emp.getSalary()));
								});
		
		userlist.stream().filter(n->n.getName().substring(0,1).equals(n.getName().substring(1,2)))
		.forEach(System.out::println);
		
		userlist.stream().collect(Collectors.groupingBy(Employee::getName))
		.entrySet().stream()
		.filter(n->n.getValue().size()>1)
		.forEach(System.out::println);;
	}

}
