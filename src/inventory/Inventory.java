package inventory;

import java.util.ArrayList;
import java.util.List;

import product.Product;

public class Inventory<T extends Product> {
	private List<InventoryItem<T>> items = new ArrayList<InventoryItem<T>>(); 

	public void addProduct(T product, int stock) {
		for (InventoryItem<T> item : items) {
			if (item.getProduct().getID().equals(product.getID())) {
				item.setStock(item.getStock() + stock);
				return;
			}
		}
		items.add(new InventoryItem<T>(product, stock));
	}

	public boolean removeProduct(T product) { 
		return items.removeIf(i -> i.getProduct() == product);
	}

	public InventoryItem<T> findItem(T product) { 
		for (InventoryItem<T> item : items) {
			if (item.getProduct() == product) {
				return item;
			}
		}
		return null;
	}

	public T findByName(String name) {
		for (InventoryItem<T> item : items) {
			if (item.getProduct().getName().equalsIgnoreCase(name)) {
				return item.getProduct();
			}
		}
		return null;
	}

	public T findByID(String id) {
		for (InventoryItem<T> item : items) { 
			if (item.getProduct().getID().equals(id)) {
				return item.getProduct();
			}
		}
		return null;
	}

	public boolean reduceStock(T product, int qty) { 
		InventoryItem<T> item = findItem(product);
		if (item == null || item.getStock() < qty) {
			return false;
		}
		item.setStock(item.getStock() - qty);
		return true;
	}

	public List<InventoryItem<T>> getItems() { 
		return List.copyOf(items);
	}

	public static <E extends Product> E findCheapest(List<E> list) {
		E cheapest = null;
		for (E item : list) {
			if (cheapest == null || item.getFinalPrice() < cheapest.getFinalPrice()) {
				cheapest = item;
			}
		}
		return cheapest;
	}
}
