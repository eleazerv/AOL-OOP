package main;

import java.text.NumberFormat;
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
