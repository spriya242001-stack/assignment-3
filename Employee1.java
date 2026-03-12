package ArraysTest;
public class Employee1 implements Taxable {
	    private int empId;
	    private String name;
	    private double salary;
	    public Employee1(int empId, String name, double salary) {
	        this.empId = empId;
	        this.name = name;
	        this.salary = salary;
	    }
	    public double calculateTax() {
	        return salary * income_sale_tax;
	    }
	    public String toString() {
	        return "Employee ID: " + empId + ", Name: " + name + ", Salary: $" +salary;
	  }
}
	