package product;

abstract public class Product {
	private String ID ; 
	private String name ; 
	private double price ; 
	private String madeBy ;
	private int stock ; 

	public Product(String iD, String name, double price, String madeBy) {
		super();
		ID = iD;
		this.name = name;
		this.price = price;
		this.madeBy = madeBy;
	}

	public int getStock() {
		return stock;
	}

	public void setStock(int stock) {
		this.stock = stock;
	}

	public abstract double getFinalPrice();

	public String getID() {
		return ID;
	}

	public void setID(String iD) {
		ID = iD;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public double getPrice() {
		return price;
	}

	public void setPrice(double price) {
		this.price = price;
	}

	public String getMadeBy() {
		return madeBy;
	}

	public void setMadeBy(String madeBy) {
		this.madeBy = madeBy;
	}


}
