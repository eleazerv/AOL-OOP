package main;

import java.text.NumberFormat;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Scanner;

import inventory.Inventory;
import inventory.InventoryItem;
import person.Cashier;
import product.ClothingProduct;
import product.ElectronicProduct;
import product.FoodProduct;
import product.Product;

public class Menu {
	private Inventory<Product> inventory;
	private Scanner scanner;
	private Cashier cashier;
	private NumberFormat currency = NumberFormat.getCurrencyInstance(Locale.forLanguageTag("id-ID"));

	public Menu(Inventory<Product> inventory, Scanner scanner, Cashier cashier) {
		this.inventory = inventory;
		this.scanner = scanner;
		this.cashier = cashier;
	}

	public void start() {
		boolean running = true;

		while (running) {
			displayMenu();
			int choice = readInt("Choose menu: ");

			if (choice == 1) {
				newTransaction();
			} else if (choice == 2) {
				viewProductsMenu();
			} else if (choice == 3) {
				searchProductMenu();
			} else if (choice == 4) {
				manageProductsMenu();
			} else if (choice == 0) {
				running = false;
				System.out.println("Thank you for shopping at SuperMart!");
			} else {
				System.out.println("Invalid menu. Please try again.");
			}
		}
	}

	private void displayMenu() {
		System.out.println("\n============================================");
		System.out.println("                 SUPERMART               ");
		System.out.println("============================================");
		System.out.println("Cashier: " + cashier.getName());
		System.out.println("--------------------------------------------");
		System.out.println("1. New Transaction");
		System.out.println("2. View Products (with Sorting)");
		System.out.println("3. Search Product");
		System.out.println("4. Manage Products (Add / Update / Delete)");
		System.out.println("0. Exit");
		System.out.println("============================================");
	}

	private void displayProducts() {
		printProductTable(inventory.getItems());
	}

	private void printProductTable(List<InventoryItem<Product>> list) {
		System.out.println("\n---------------- PRODUCT LIST --------------");
		System.out.printf("%-8s %-20s %-14s %-14s %s%n", "ID", "Product", "Category", "Price", "Stock");
		System.out.println("---------------------------------------------------------------");

		if (list.isEmpty()) {
			System.out.println("No products found.");
		} else {
			for (InventoryItem<Product> item : list) {
				Product product = item.getProduct();
				String status = "";
				if (product.getFinalPrice() <= 0) {
					status = " (Unavailable)";
				}
				System.out.printf("%-8s %-20s %-14s %-14s %d%s%n",
						product.getID(), product.getName(), getCategory(product),
						money(product.getFinalPrice()), item.getStock(), status);
			}
		}
		System.out.println("---------------------------------------------------------------");
	}

	private void viewProductsMenu() {
		printProductTable(inventory.getItems());

		boolean sorting = true;
		while (sorting) {
			System.out.println("\n--- SORT OPTIONS ---");
			System.out.println("1. Sort by Name (A - Z)");
			System.out.println("2. Sort by Price (Low - High)");
			System.out.println("3. Sort by Price (High - Low)");
			System.out.println("4. Sort by Stock (Low - High)");
			System.out.println("0. Back to Main Menu");

			int choice = readInt("Choose sort option: ");
			if (choice == 1) {
				printProductTable(inventory.getSortedByName());
			} else if (choice == 2) {
				printProductTable(inventory.getSortedByPriceAsc());
			} else if (choice == 3) {
				printProductTable(inventory.getSortedByPriceDesc());
			} else if (choice == 4) {
				printProductTable(inventory.getSortedByStockAsc());
			} else if (choice == 0) {
				sorting = false;
			} else {
				System.out.println("Invalid option.");
			}
		}
	}

	private void searchProductMenu() {
		System.out.println("\n--- SEARCH PRODUCT ---");
		System.out.println("1. Search by Name (Keyword)");
		System.out.println("2. Search by ID");
		System.out.println("0. Back to Main Menu");

		int choice = readInt("Choose search option: ");
		if (choice == 1) {
			System.out.print("Enter product keyword: ");
			String keyword = scanner.nextLine().trim();
			List<InventoryItem<Product>> results = inventory.searchByKeyword(keyword);
			printProductTable(results);
		} else if (choice == 2) {
			System.out.print("Enter product ID: ");
			String id = scanner.nextLine().trim();
			InventoryItem<Product> item = inventory.findItemByID(id);
			List<InventoryItem<Product>> results = new ArrayList<InventoryItem<Product>>();
			if (item != null) {
				results.add(item);
			}
			printProductTable(results);
		} else if (choice != 0) {
			System.out.println("Invalid option.");
		}
	}

	private void manageProductsMenu() {
		boolean managing = true;
		while (managing) {
			System.out.println("\n--- MANAGE PRODUCTS ---");
			System.out.println("1. Add New Product");
			System.out.println("2. Update Stock / Price");
			System.out.println("3. Delete Product");
			System.out.println("0. Back to Main Menu");

			int choice = readInt("Choose option: ");
			if (choice == 1) {
				addNewProduct();
			} else if (choice == 2) {
				updateProduct();
			} else if (choice == 3) {
				deleteProduct();
			} else if (choice == 0) {
				managing = false;
			} else {
				System.out.println("Invalid option.");
			}
		}
	}

	private void addNewProduct() {
		System.out.println("\n--- ADD NEW PRODUCT ---");
		System.out.println("Select Category: 1. Food | 2. Clothing | 3. Electronic | 0. Exit");
		int cat; 
		do { 
			cat = readInt("Category: "); 
			if (cat == 0) return ; 
			if (cat < 0 || cat > 3) {
				System.out.println("Invalid category."); 
			} 
		} while (cat < 0 || cat > 3); 

		String id; 
		boolean idValid; 
		do { 
			System.out.print("Product ID: "); 
			id = scanner.nextLine().trim(); 
			idValid = true; 
			if (id.isEmpty()) { 
				System.out.println("Product ID cannot be empty.");
				idValid = false;
			} else if (inventory.findByID(id) != null) {
				System.out.println("Product ID already exists!"); 
				idValid = false; 
			} 
		} while (!idValid);

		String name; 
		do { 
			System.out.print("Product Name: "); 
			name = scanner.nextLine().trim(); 
			if (name.isEmpty()) {
				System.out.println("Product name cannot be empty."); 
			} 
		} while (name.isEmpty()); 
		double price = readDouble("Base Price: ");
		System.out.print("Brand / Made By: ");
		String madeBy = scanner.nextLine().trim();
		int stock; 
		do { 
			stock = readInt("Initial Stock: ");
			if (stock < 0) {
				System.out.println("Stock cannot be negative.");
			} 
		} while (stock < 0); 

		if (cat == 1) {
			int days; 
			do { 
				days = readInt("Days until expiry: "); 
				if (days < 0) { 
					System.out.println("Days until expiry cannot be negative."); 
				} 
			} while (days < 0); 
			inventory.addProduct(new FoodProduct(id, name, price, madeBy,
					LocalDate.now().plusDays(days)), stock);
		} else if (cat == 2) {
			System.out.print("Size (S/M/L/XL): ");
			String size = scanner.nextLine().trim();
			inventory.addProduct(new ClothingProduct(id, name, price, madeBy, size), stock);
		} else if (cat == 3) {
			int warranty = readInt("Warranty (months): ");
			inventory.addProduct(new ElectronicProduct(id, name, price, madeBy, warranty), stock);
		}
		System.out.println("Product successfully added!");
	}

	private void updateProduct() {
		displayProducts();
		System.out.print("Enter Product ID to update: ");
		String id = scanner.nextLine().trim();

		InventoryItem<Product> item = inventory.findItemByID(id);
		if (item == null) {
			System.out.println("Product not found.");
			return;
		}

		System.out.println("1. Update Stock | 2. Update Base Price");
		int opt = readInt("Choose what to update: ");
		if (opt == 1) {
			int newStock; 
			do { 
				newStock = readInt("Enter new stock: "); 
				if (newStock < 0) { 
					System.out.println("Stock cannot be negative."); 
				} 
			} while (newStock < 0); 
			item.setStock(newStock); 
			System.out.println("Stock updated!"); 
		} else if (opt == 2) {
			double newPrice = readDouble("Enter new base price: ");
			item.getProduct().setPrice(newPrice);
			System.out.println("Price updated!");
		} else {
			System.out.println("Invalid option.");
		}
	}

	private void deleteProduct() {
		displayProducts();
		System.out.println("1. Delete by Product ID");
		System.out.println("2. Delete by Exact Product Name");
		System.out.println("0. Cancel");

		int opt = readInt("Choose delete option: ");
		if (opt == 1) {
			System.out.print("Enter Product ID to delete: ");
			String id = scanner.nextLine().trim();

			if (inventory.removeProductByID(id)) {
				System.out.println("Product successfully deleted!");
			} else {
				System.out.println("Product not found.");
			}
		} else if (opt == 2) {
			System.out.print("Enter exact Product Name to delete: ");
			String name = scanner.nextLine().trim();

			if (inventory.removeProductByExactName(name)) {
				System.out.println("Product successfully deleted!");
			} else {
				System.out.println("Product not found (make sure the full name matches).");
			}
		} else if (opt != 0) {
			System.out.println("Invalid option.");
		}
	}

	private void newTransaction() {
		if (inventory.getItems().isEmpty()) {
			System.out.println("There are no products in the inventory.");
			return;
		}

		List<TransactionItems> cart = new ArrayList<TransactionItems>();
		boolean addMore = true;

		while (addMore) {
			displayProducts();
			System.out.print("Enter product ID : ");
			String id = scanner.nextLine().trim();

			if (id.equals("0")) {
				break;
			}

			Product product = inventory.findByID(id);
			if (product == null) {
				System.out.println("Product not found.");
				continue;
			}

			InventoryItem<Product> inventoryItem = inventory.findItem(product);
			int availableStock = inventoryItem.getStock() - getCartQuantity(cart, product);

			if (availableStock <= 0 || product.getFinalPrice() <= 0) {
				System.out.println("This product is unavailable.");
				continue;
			}

			System.out.println("Product : " + product.getName());
			System.out.println("Category: " + getCategory(product));
			System.out.println("Price   : " + money(product.getFinalPrice()));
			System.out.println("Stock   : " + availableStock);

			int qty = readInt("Quantity: ");
			if (qty <= 0 || qty > availableStock) {
				System.out.println("Invalid quantity. Available stock: " + availableStock);
				continue;
			}

			addToCart(cart, product, qty);
			System.out.println("Product added to cart.");

			System.out.print("Add another product? (Y/N): ");
			addMore = scanner.nextLine().trim().equalsIgnoreCase("Y");
		}

		if (cart.isEmpty()) {
			System.out.println("Transaction cancelled. Cart is empty.");
			return;
		}

		Transaction transaction = new Transaction(cashier);
		for (TransactionItems item : cart) {
			transaction.addItems(item);
		}

		displayCart(cart, transaction.getTotal());

		boolean paymentSelected = false;
		double cashGiven = 0;

		while (!paymentSelected) {
			System.out.println("\n------------- PAYMENT METHOD --------------");
			System.out.println("1. Cash");
			System.out.println("2. QRIS");
			System.out.println("0. Cancel transaction");
			int choice = readInt("Choose payment method: ");

			if (choice == 1) {
				cashGiven = readDouble("Cash received: ");
				if (cashGiven < transaction.getTotal()) {
					System.out.println("Insufficient cash. Please enter again.");
				} else {
					transaction.setPayment(new CashPayment(cashGiven));
					paymentSelected = true;
				}
			} else if (choice == 2) {
				System.out.print("Confirm that QRIS payment has been received? (Y/N): ");
				String confirm = scanner.nextLine().trim();
				if (confirm.equalsIgnoreCase("Y")) {
					transaction.setPayment(new QrisPayment());
					paymentSelected = true;
				} else {
					System.out.println("QRIS payment was not confirmed.");
				}
			} else if (choice == 0) {
				System.out.println("Transaction cancelled.");
				return;
			} else {
				System.out.println("Invalid payment method.");
			}
		}

		if (transaction.checkout()) {
			for (TransactionItems item : cart) {
				inventory.reduceStock(item.getProduct(), item.getQuantity());
			}
			PaymentReceipt.printReceipt(transaction, cashier, cashGiven);
		} else {
			System.out.println("Payment failed. Transaction was not completed.");
		}
	}

	private void displayCart(List<TransactionItems> cart, double total) {
		System.out.println("\n--------------- ORDER SUMMARY -------------");
		System.out.printf("%-20s %5s %14s%n", "Product", "Qty", "Subtotal");
		System.out.println("--------------------------------------------");

		for (TransactionItems item : cart) {
			System.out.printf("%-20s %5d %14s%n", item.getProduct().getName(),
					item.getQuantity(), money(item.getSubTotal()));
		}

		System.out.println("--------------------------------------------");
		System.out.println("Total: " + money(total));
	}

	private void addToCart(List<TransactionItems> cart, Product product, int qty) {
		for (TransactionItems item : cart) {
			if (item.getProduct().getID().equals(product.getID())) {
				item.setQuantity(item.getQuantity() + qty);
				return;
			}
		}
		cart.add(new TransactionItems(product, qty));
	}

	private int getCartQuantity(List<TransactionItems> cart, Product product) {
		for (TransactionItems item : cart) {
			if (item.getProduct().getID().equals(product.getID())) {
				return item.getQuantity();
			}
		}
		return 0;
	}

	private String getCategory(Product product) {
		if (product instanceof FoodProduct) {
			return "Food";
		} else if (product instanceof ClothingProduct) {
			return "Clothing";
		} else if (product instanceof ElectronicProduct) {
			return "Electronic";
		}
		return "Other";
	}

	private int readInt(String prompt) {
		while (true) {
			System.out.print(prompt);
			try {
				return Integer.parseInt(scanner.nextLine().trim());
			} catch (NumberFormatException e) {
				System.out.println("Please enter a valid number.");
			}
		}
	}

	private double readDouble(String prompt) {
		while (true) {
			System.out.print(prompt);
			try {
				double amount = Double.parseDouble(scanner.nextLine().trim());
				if (amount >= 0) {
					return amount;
				}
				System.out.println("Amount cannot be negative.");
			} catch (NumberFormatException e) {
				System.out.println("Please enter a valid amount.");
			}
		}
	}

	private String money(double amount) {
		return currency.format(amount);
	}
}
