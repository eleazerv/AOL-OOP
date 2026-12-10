package inventory;

import java.util.ArrayList;
import java.util.List;
import java.util.Comparator;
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

	public boolean removeProductByExactName(String name) {
		return items.removeIf(i -> i.getProduct().getName().equalsIgnoreCase(name));
	}
	
	public boolean removeProductByID(String id) {
		return items.removeIf(i -> i.getProduct().getID().equalsIgnoreCase(id));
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
	
	//Searching for an item that don't have to match the 
	public List<InventoryItem<T>> searchByKeyword(String keyword) {
		List<InventoryItem<T>> results = new ArrayList<InventoryItem<T>>();
		for (InventoryItem<T> item : items) {
			if (item.getProduct().getName().toLowerCase().contains(keyword.toLowerCase())) {
				results.add(item);
			}
		}
		return results;
	}
	
	public InventoryItem<T> findItemByID(String id) {
		for (InventoryItem<T> item : items) {
			if (item.getProduct().getID().equalsIgnoreCase(id)) {
				return item;
			}
		}
		return null;
	}
	
	//sorting
	public List<InventoryItem<T>> getSortedByName() {
		List<InventoryItem<T>> sorted = new ArrayList<InventoryItem<T>>(items);
		sorted.sort(new Comparator<InventoryItem<T>>() {
			@Override
			public int compare(InventoryItem<T> a, InventoryItem<T> b) {
				return a.getProduct().getName().compareToIgnoreCase(b.getProduct().getName());
			}
		});
		return sorted;
	}
	
	public List<InventoryItem<T>> getSortedByPriceAsc() {
		List<InventoryItem<T>> sorted = new ArrayList<InventoryItem<T>>(items);
		sorted.sort(new Comparator<InventoryItem<T>>() {
			@Override
			public int compare(InventoryItem<T> a, InventoryItem<T> b) {
				return Double.compare(a.getProduct().getFinalPrice(), b.getProduct().getFinalPrice());
			}
		});
		return sorted;
	}
	
	public List<InventoryItem<T>> getSortedByPriceDesc() {
		List<InventoryItem<T>> sorted = new ArrayList<InventoryItem<T>>(items);
		sorted.sort(new Comparator<InventoryItem<T>>() {
			@Override
			public int compare(InventoryItem<T> a, InventoryItem<T> b) {
				return Double.compare(b.getProduct().getFinalPrice(), a.getProduct().getFinalPrice());
			}
		});
		return sorted;
	}
	
	public List<InventoryItem<T>> getSortedByStockAsc() {
		List<InventoryItem<T>> sorted = new ArrayList<InventoryItem<T>>(items);
		sorted.sort(new Comparator<InventoryItem<T>>() {
			@Override
			public int compare(InventoryItem<T> a, InventoryItem<T> b) {
				return Integer.compare(a.getStock(), b.getStock());
			}
		});
		return sorted;
	}
	
}
