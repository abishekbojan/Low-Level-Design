package paymentMethod;

public class PaymentService {
    public void processPayment(Payment paymentMethod) {
        // if(paymentMethod.equals("CreditCard")){
        // System.out.println("Processsing Credit Card Payment");
        // }else if(paymentMethod.equals("PayPal")){
        // System.out.println("Processsing PayPal Payment");
        // }else if(paymentMethod.equals("Debit Card")){
        // System.out.println("Processsing Debit Card Payment");
        // }
        paymentMethod.pay();
    }

    public void processPayment(DebitCardPayment debitCardPayment) {

    }
}
