
package main;

import java.time.LocalDate;
import java.util.Scanner;

import inventory.Inventory;
import person.Cashier;
import product.ClothingProduct;
import product.ElectronicProduct;
import product.FoodProduct;
import product.Product;

public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        Inventory<Product> inventory = new Inventory<Product>();

        // sample
        inventory.addProduct(
                new FoodProduct("FD001", "Bread", 15000, "Sari Roti",
                        LocalDate.now().plusDays(20)), 20);

        inventory.addProduct(
                new ClothingProduct("CL001", "T-Shirt", 75000, "Uniqlo",
                        "M"), 15);

        inventory.addProduct(
                new ElectronicProduct("EL001", "Headphones", 200000,
                        "Sony", 12), 10);

        // cashier
        Cashier cashier = new Cashier("CS001", "Brenda");

        // start menu
        Menu menu = new Menu(inventory, scanner, cashier);
        menu.start();

        scanner.close();
    }
}
