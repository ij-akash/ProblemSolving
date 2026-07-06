package problem_solving;

public class Transaction {

	private int id;
	private double amount;
	private String type;
	
	public Transaction(int id, double amount, String type) {
		super();
		this.id = id;
		this.amount = amount;
		this.type = type;
	}
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public double getAmount() {
		return amount;
	}
	public void setAmount(double amount) {
		this.amount = amount;
	}
	public String getType() {
		return type;
	}
	public void setType(String type) {
		this.type = type;
	}
	@Override
	public String toString() {
		return "Transaction [id=" + id + ", amount=" + amount + ", type=" + type + "]";
	}
	
	
}
