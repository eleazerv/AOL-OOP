package main;

public class CashPayment implements Payable {
    private double cashGiven;

    public CashPayment(double cashGiven) {
    	this.cashGiven = cashGiven;
    }

    @Override
    public boolean pay(double amount) { return cashGiven >= amount; }

    @Override
    public String getMethodName() { return "Cash"; }
}
