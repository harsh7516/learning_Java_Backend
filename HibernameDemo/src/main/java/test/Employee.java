package test;

public class Employee {
	private int id;
	private String name;
	private double sallary;
	
	public Employee(String string, int i)
	{}
	
	public Employee(String name,double salary)
	{
		super();
		this.name=name;
		this.sallary=salary;
		
	}

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public double getSallary() {
		return sallary;
	}

	public void setSallary(double sallary) {
		this.sallary = sallary;
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub

	}

}
