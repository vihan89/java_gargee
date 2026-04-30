interface CardPayment {
    void processCardPayment();
    void refundCardPayment();
}

interface UPIPayment {
    void processUPIPayment();
    void refundUPIPayment();
}

class PaymentGateway implements CardPayment, UPIPayment {
    public void processCardPayment() { System.out.println("Card processed"); }
    public void refundCardPayment() { System.out.println("Card refunded"); }
    public void processUPIPayment() { System.out.println("UPI processed"); }
    public void refundUPIPayment() { System.out.println("UPI refunded"); }
}

public class Main {
    public static void main(String[] args) {
        PaymentGateway pg = new PaymentGateway();
        pg.processCardPayment();
        pg.refundCardPayment();
        pg.processUPIPayment();
        pg.refundUPIPayment();
    }
}
