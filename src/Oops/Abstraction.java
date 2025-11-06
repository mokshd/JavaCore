package Oops;

abstract class Payment{
    abstract void processPayment();
}

class  CreditCardPayment extends Payment{

    @Override
    void processPayment() {
        System.out.println("Payment through CreditCard");
    }
}

public class Abstraction {

    public static void main(String[] args) {
        Payment payment=new CreditCardPayment();
        payment.processPayment();
    }


}
