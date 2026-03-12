package ArraysTest;
public class Products implements Taxable {
	    private int pid;
	    private double price;
	    private int quantity;
	    public Products(int pid, double price, int quantity) {
	        this.pid = pid;
	        this.price = price;
	        this.quantity = quantity;
	    }
	    public double calculateTax() {
	        return price * quantity * sale_tax_rate;
	    }

	    @Override
	    public String toString() {
	        return "Product ID: " + pid + ", Price: $" + price + ", Quantity: " + quantity;
	  }
}

	