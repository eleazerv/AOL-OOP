package main;

import java.util.ArrayList;
import java.util.List; 

class Transaction {
    private ArrayList<TransactionItems> items = new ArrayList<TransactionItems>();
    private Payable payment;
    private boolean paid = false;

	public Transaction() {
		this.items = new ArrayList<TransactionItems>(); 
	}

	public List<TransactionItems> getItems() { 
		return List.copyOf(items); 
	}

	public void addItems(TransactionItems item) {
		items.add(item);
	}

	public boolean checkout() {
		if (!paid && payment.pay(getTotal())) { 
			paid = true; 
		} 
		return paid; 
	} 

	public String getPayment() {
		return payment.getMethodName();
	}
	public void setPayment(Payable payment) {
		this.payment = payment;
	}
	public boolean isPaid() {
		return paid;
	}
	public double getTotal() {
		double total = 0 ; 
		for (TransactionItems item : items) { 
			total += item.getSubTotal() ; 
		} 
		return total; 
	}

}
