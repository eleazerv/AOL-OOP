
package main;

import java.text.NumberFormat;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.Locale;
import person.Cashier;

public class PaymentReceipt {

    private static NumberFormat currency =
            NumberFormat.getCurrencyInstance(new Locale("id", "ID"));

    public static void printReceipt(Transaction transaction, Cashier cashier, double cashGiven) {

        DateTimeFormatter formatter =
                DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm:ss");

        List<TransactionItems> items = transaction.getItems();

        System.out.println("\n============================================");
        System.out.println("                 SUPERMART");
        System.out.println("            TRANSACTION RECEIPT");
        System.out.println("============================================");
        System.out.println("Date    : " + LocalDateTime.now().format(formatter));
        System.out.println("Cashier : " + cashier.getName());
        System.out.println("--------------------------------------------");

        for (TransactionItems item : items) {
            System.out.println(item.getProduct().getName()
                    + " (" + item.getQuantity() + "x)"
                    + " : " + money(item.getSubTotal()));
        }

        System.out.println("--------------------------------------------");
        System.out.println("Total   : " + money(transaction.getTotal()));
        System.out.println("Payment : " + transaction.getPayment());

        if (transaction.getPayment().equals("Cash")) {
            System.out.println("Cash    : " + money(cashGiven));
            System.out.println("Change  : " + money(cashGiven - transaction.getTotal()));
        }

        System.out.println("--------------------------------------------");
        System.out.println("           Thank you for shopping!");
        System.out.println("============================================");
    }

    private static String money(double amount) {
        return currency.format(amount);
    }
}
