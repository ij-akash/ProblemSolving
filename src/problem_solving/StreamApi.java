package problem_solving;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Stack;
import java.util.function.Function;
import java.util.stream.Collector;
import java.util.stream.Collectors;

public class StreamApi {

	public static void main(String[] args) {
		List<Integer> numList = Arrays.asList(1,2,3,4,4,5,6,7);
		
		List<Integer> evenNum = numList.stream().filter(n->n%2==0).collect(Collectors.toList());
		System.out.println(evenNum);
		
		List<String> strList = Arrays.asList("inffanntff", "jeeeroi", "akaashbbb", "jero", "aakashh");
		List<String> uppercase = strList.stream().map(String::toUpperCase).distinct().collect(Collectors.toList());
		System.out.println(uppercase);
		
		List<String> removeDuplicate = strList.stream().collect(Collectors.groupingBy(n->n,Collectors.counting()))
				.entrySet().stream().filter(e->e.getValue()==1).map(e->e.getKey()).collect(Collectors.toList());
		System.out.println(removeDuplicate);
		
		List<Integer> removeFrequency = numList.stream().filter(n-> Collections.frequency(numList, n) == 1)
				.toList();
		System.out.println(removeFrequency);
		
		int sum = numList.stream().mapToInt(i->i.intValue()).sum();
		int sum1 = numList.stream().reduce(Integer::sum).orElse(0);
		int sum2 = numList.stream().collect(Collectors.summingInt(i->i));
		System.out.println("value : " + sum1);
		
		Long duplicateSum = numList.stream().collect(Collectors.groupingBy(n->n,Collectors.counting()))
				.entrySet().stream().filter(e->e.getValue()>1)
				.map(e->e.getKey()*e.getValue()).reduce(10l,(a,b)->a+b);
		System.out.println(duplicateSum);
		
		Employee e1 = new Employee(1,"infant",10000, "cse", 25);
		Employee e2 = new Employee(2,"jjero",20000, "it", 30);
		Employee e3 = new Employee(3,"akash",30000 , "it" , 35);
		Employee e4 = new Employee(4,"akash",40000 , "cse" , 45);
		Employee e5 = new Employee(1,"infant",10000, "it" , 50);
		Employee e6 = new Employee(2,"infant",10000, "it" , 55);
		Employee e7 = new Employee(2,"infant",20000, "it" , 55);
		
		List<Employee> userlist = new ArrayList<Employee>();
		userlist.add(e1);
		userlist.add(e2);
		userlist.add(e3);
		userlist.add(e4);
		userlist.add(e5);
		userlist.add(e6);
		userlist.add(e7);
		
		userlist.stream()
		.sorted(Comparator.comparing(Employee::getName)
				.thenComparing(Employee::getSalary, Comparator.reverseOrder())
				.thenComparing((a,b)->Integer.compare(b.getId(), a.getId())))
		.collect(Collectors.groupingBy(Employee::getDepartment)).entrySet().stream()
		.forEach(m-> {
			System.out.println(m.getKey());
			m.getValue().forEach(System.out::println);
		});
		
		numList.stream().max((a,b) -> Integer.compare(a, b)).ifPresent(n->System.out.println("Max value : " + n));
		strList.stream().max((a,b)-> a.length()-b.length()).ifPresent(n->System.out.println("Max Character : " + n));
		strList.stream().sorted((a,b)-> a.length()-b.length()).forEach(System.out::println);
		strList.stream().sorted((a,b)-> b.length()-a.length()).skip(1).findFirst()
		.ifPresent(n->System.out.println("second max character: " + n));
		
		userlist.stream().sorted(Comparator.comparing(Employee::getSalary,Comparator.reverseOrder())).limit(2)
				.forEach(System.out::println);
		
		System.out.println("Count : " + strList.stream().filter(n->n.startsWith("a")).count());
		System.out.println("Count : " + userlist.stream().filter(n->n.getName().startsWith("i")).count());
		
		strList.stream().collect(Collectors.groupingBy(n->n.chars(),Collectors.counting()))
		.entrySet().stream().filter(n->n.getValue()>=2).forEach(n->System.out.println("repeated value : " + n.getValue()));
		
		strList.stream().map((n)->{
			HashSet<Character> set = new HashSet<>();
			for(char ch: n.toCharArray()) {
				if(set.contains(ch)) {
					return ch;
				}
				set.add(ch);
			}
			return "No duplicates";
		}).forEach(System.out::println);
		
		String str="asdfgghjkklfasd";
		List<Character> list = new ArrayList<>();
		if(str.length()>1) {
			Stack<Character> stack = new Stack<>();
			for(char ch : str.toCharArray()) {
				if(stack.empty()) {
					stack.push(ch);
				}else if(stack.peek().equals(ch)) {
					list.add(ch);
					stack.pop();
				} else {
					stack.push(ch);
				}
			}
			System.out.println(list);
		}else {
			System.out.println("No duplicates");
		}
		
		
		strList.stream().map((str1)->{
			List<Character> list1 = new ArrayList<>();
			if(str1.length()>1) {
				Stack<Character> stack = new Stack<>();
				for(char ch : str1.toCharArray()) {
					if(stack.empty()) {
						stack.push(ch);
					}else if(stack.peek().equals(ch)) {
						list1.add(ch);
						stack.pop();
					} else {
						stack.push(ch);
					}
				}
				return list1;
			}else {
				return list1;
			}
		}).forEach(System.out::println);
		
		String value = "swiss";
		HashMap<Character, Integer> map = new HashMap<>();
		for(int i=0;i<value.length();i++) {
			map.put(value.charAt(i), map.getOrDefault(value.charAt(i), 0)+1);
		}
		System.out.println("non repetative word");
		for(Map.Entry<Character, Integer> entry: map.entrySet()) {
			if(entry.getValue()==1) {
				System.out.println(entry.getKey());
				break;
			}
		}
		
		value.chars().mapToObj(c->(char) c).collect(Collectors
				.groupingBy(Function.identity(), LinkedHashMap::new, Collectors.counting()))
		.entrySet().stream()
				.filter(m->m.getValue()==1).findFirst().map(c->c.getKey()).ifPresent(System.out::println);
		
	}
	
	
}
