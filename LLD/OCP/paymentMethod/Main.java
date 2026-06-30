package paymentMethod;

public class Main {
    public static void main(String[] args) {
        PaymentService paymentService =new PaymentService();
        // paymentService.processPayment("CreditCard");
        // paymentService.processPayment("Debit Card");
        // paymentService.processPayment("PayPal");
        paymentService.processPayment(new CreditCardPayment());
        paymentService.processPayment(new DebitCardPayment());
        // paymentService.processPayment(new PayPalPayment());
    }
}
