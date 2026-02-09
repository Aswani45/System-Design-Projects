package BookMyShow.Entity;

public class UPIPayment implements Payment {
    @Override
    public void makePayment() {
        System.out.println("UPI Payment made");
    }
}
