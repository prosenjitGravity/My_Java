package Akaay_Alone.Collections.Interface_Implements;

class DebitCard implements PaymentMethod{

    @Override
    public void pay() {
        System.out.println("Payment via Debit Card");
    }
}
class CreditCard implements PaymentMethod{
    @Override
    public void pay() {
        System.out.println("Payment via Credit Card");
    }
}
class UPI implements PaymentMethod{
    @Override
    public void pay(){
        System.out.println("Payment via UPI");
    }
}
public class InternetPaymentMethodDemo {
    public static void makePayment(PaymentMethod pm){
        System.out.println("the Payment method is  : "+pm);
        pm.pay();
    }
    public static void main(String[] args){
//        makePayment(new DebitCard());
        PaymentMethod pm = new UPI();
        makePayment(pm);
    }
}
