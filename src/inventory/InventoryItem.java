package inventory;

import product.Product;

public class InventoryItem<T extends Product> {
	private T product;
	private int stock;

	public InventoryItem(T product, int stock) {
		this.product = product;
		this.stock = stock;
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
}
