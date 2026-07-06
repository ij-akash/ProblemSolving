package problem_solving;


public class Employee implements Comparable<Employee>{
	
	private long salary;
	private String name;
	private int id;
	private String department;
	private int age;
	
	Employee(int id, String name, long salary, String department, int age){
		this.salary = salary;
		this.name = name;
		this.id = id;
		this.department = department;
		this.age = age;
	}
	
	

	@Override
	public String toString() {
		return "Employee [salary=" + salary + ", name=" + name + ", id=" + id + ", Department=" + department + "]";
	}



	public long getSalary() {
		return salary;
	}

	public void setSalary(long salary) {
		this.salary = salary;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}



	public String getDepartment() {
		return department;
	}



	public void setDepartment(String department) {
		this.department = department;
	}

	

	public int getAge() {
		return age;
	}



	public void setAge(int age) {
		this.age = age;
	}



	@Override
	public int compareTo(Employee o) {
		
		return this.id - o.getId();
	}
	
	
}

