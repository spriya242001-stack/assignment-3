package ArraysTest;
import java.util.*;
public class DriverMain {
	public static void main(String[] args) {
		Scanner s = new Scanner(System.in);
		System.out.println("Enter Employee Details:");
		System.out.print("Employee ID: ");
		int empId = s.nextInt();
        s.nextLine(); 
        System.out.print("Name: ");
        String name = s.nextLine();
        System.out.print("Salary: ");
        double salary = s.nextDouble();

        Employee1 emp = new Employee1(empId, name, salary);
        double incomeTax = emp.calculateTax();
        System.out.println( emp);
        System.out.println("Income Tax: " + incomeTax);
        System.out.println("Enter Product Details:");
        System.out.print("Product ID: ");
        int pid = s.nextInt();
        System.out.print("Price per unit: ");
        double price = s.nextDouble();
        System.out.print("Quantity: ");
        int quantity = s.nextInt();
        Products pro = new Products(pid, price, quantity);
        double salesTax = pro.calculateTax();
        System.out.println( pro);
        System.out.println("Sales Tax: " + salesTax);
        s.close();
   }

}
       