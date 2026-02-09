package BookMyShow.Entity;

public class Address {
    String city;
    String street;
    int pinCode;

    public Address(String city, String street, int pinCode) {
        this.city = city;
        this.street = street;
        this.pinCode = pinCode;
    }
}
