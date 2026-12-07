package main;

import product.Product;

public class TransactionItems {
	private Product product ; 
	private int quantity ; 
	private double subTotal ;
	public TransactionItems(Product product, int quantity) {
		super();
		this.product = product;
		this.quantity = quantity;
		this.subTotal = product.getFinalPrice() * quantity ;
	}
	public Product getProduct() {
		return product;
	}	
	public int getQuantity() {
		return quantity;
	}
	public void setQuantity(int quantity) {
		this.quantity = quantity;
		this.subTotal = product.getFinalPrice() * quantity ; 
	}
	public double getSubTotal() {
		return subTotal;
	}







	
	
	
}
