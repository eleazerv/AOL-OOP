package inventory;

import java.time.LocalDate;

import product.Product;

public class InventoryItem<T extends Product> {
	private T product;
	private int stock;
	private LocalDate dateAdded;

	public InventoryItem(T product, int stock) {
		this.product = product;
		this.stock = stock;
		this.dateAdded = LocalDate.now(); 
	}

	public T getProduct() {
		return product;
	}

	public int getStock() {
		return stock;
	}

	public void setStock(int stock) {
		this.stock = stock;
	}

	public LocalDate getDateAdded() {
		return dateAdded;
	}
}
