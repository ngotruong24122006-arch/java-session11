package bai2;

public class Main {
    public static void main(String[] args) {

        Payment[] payments = new Payment[] {
                new CashPayment(100),
                new CreditCardPayment(200),
                new EWalletPayment(300)
        };

        for (Payment p : payments) {

            p.pay();
            p.printAmount();

            if (p instanceof Refundable) {
                Refundable r = (Refundable) p;
                r.refund();
            }

            System.out.println("-------------------");
        }
    }
}
