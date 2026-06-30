package paymentMethod;
public class CreditCardPayment implements Payment {
    @Override
    public void pay() {
        System.out.println("Processsing Credit Card Payment");
    }
}
