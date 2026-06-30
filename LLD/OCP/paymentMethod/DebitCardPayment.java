package paymentMethod;

public class DebitCardPayment implements Payment {
    @Override
    public void pay() {
        System.out.println("Processing Debit Card Payment");
    }
}

