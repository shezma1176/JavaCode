class CashRegister {
    private double purchase;
    private double payment;
    private int itemCount;

    public CashRegister() {
        purchase = 0;
        payment = 0;
        itemCount = 0;
    }

    public void recordPurchase(double amount) {
        if (amount < 0) {
            return;
        }
        purchase += amount;
        itemCount++;
    }

    public void applyDiscount(double amountOff) {
        if (amountOff < 0) {
            return;
        }
        purchase -= amountOff;
        if (purchase < 0) {
            purchase = 0;
        }
    }

    public void receivePayment(double amount) {
        if (amount < 0) {
            return;
        }
        payment += amount;
    }

    public double getTotalDue() {
        return purchase;
    }

    public double getAmountPaid() {
        return payment;
    }

    public int getItemCount() {
        return itemCount;
    }

    public double getAmountRemaining() {
        if (payment >= purchase) {
            return 0;
        }
        return purchase - payment;
    }

    public double giveChange() {
        double change = 0;
        if (payment > purchase) {
            change = payment - purchase;
        }
        purchase = 0;
        payment = 0;
        itemCount = 0;
        return change;
    }

}

public class CashRegisterHW{
    public static void main(String[] args) {
        CashRegister register = new CashRegister();
        register.recordPurchase(12.50);
        register.recordPurchase(5.00);
        register.recordPurchase(5.00);
        register.applyDiscount(2.25);
        register.receivePayment(25.00);

        System.out.println("Items: " + register.getItemCount());
        System.out.println("Total due: " + register.getTotalDue());
        System.out.println("Change: " + register.giveChange());
    }
}
