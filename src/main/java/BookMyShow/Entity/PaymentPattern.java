package BookMyShow.Entity;

public class PaymentPattern {
    int id;
    Payment paymentMethod;

    public PaymentPattern(int id, Payment paymentMethod) {
        this.id = id;
        this.paymentMethod = paymentMethod;
    }

    public void makePayment() {
        paymentMethod.makePayment();
    }
}
