package inventory;

import java.util.ArrayList;
import java.util.List;

import product.Product;

public class Inventory<T extends Product> {
	private List<T> items = new ArrayList<T>();

	public void add(T item) {
		items.add(item);
	}

	public boolean remove(T item) {
		return items.remove(item);
	}

	public T findByName(String name) {
		for (T item : items) {
			if (item.getName().equalsIgnoreCase(name)) {
				return item;
			}
		}
		return null;
	}

	public T findByID(String id) {
		for (T item : items) {
			if (item.getID().equals(id)) {
				return item;
			}
		}
		return null;
	}

	public List<T> getAll() {
		return List.copyOf(items);
	}

	// generic method: cari item dengan harga akhir termurah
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
