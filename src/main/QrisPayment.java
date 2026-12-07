package main;

public class QrisPayment implements Payable {
    @Override
    public boolean pay(double amount) { return true; }

    @Override
    public String getMethodName() { return "QRIS"; }
}
