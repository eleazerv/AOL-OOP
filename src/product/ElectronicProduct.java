package product;

public class ElectronicProduct extends Product {
	private int warrantyMonths ;

	public ElectronicProduct(String iD, String name, double price, String madeBy, int warrantyMonths) {
		super(iD, name, price, madeBy);
		this.warrantyMonths = warrantyMonths;
	}

	public int getWarrantyMonths() {
		return warrantyMonths;
	}

	public void setWarrantyMonths(int warrantyMonths) {
		this.warrantyMonths = warrantyMonths;
	}

	@Override
	public double getFinalPrice() {
		return getPrice() * 1.10 ; 
	}





}
