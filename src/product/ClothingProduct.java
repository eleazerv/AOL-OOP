package product;

public class ClothingProduct extends Product{
	private String size ;

	public ClothingProduct(String iD, String name, double price, String madeBy, String size) {
		super(iD, name, price, madeBy);
		this.size = size;
	} 
	
	@Override
	public double getFinalPrice() {
		// TODO Auto-generated method stub
		return this.getPrice() ; 
	}

	public String getSize() {
		return size;
	}

	public void setSize(String size) {
		this.size = size;
	}
	
	
}
