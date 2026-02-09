package BookMyShow.Entity;

public class CardPayment implements Payment {
    @Override
    public void makePayment() {
        System.out.println("Card Payment made");
    }
}
