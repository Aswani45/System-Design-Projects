package BookMyShow.Entity;

import java.time.LocalDateTime;
import java.util.List;


public class Booking {
    private int id;
    private User user;
    private Show show;
    private List<ShowSeat> bookedSeats;
    private LocalDateTime bookingTime;
    private int totalAmount;
    private boolean confirmed;

    public Booking(int id, User user, Show show, List<ShowSeat> seats) {
        this.id = id;
        this.user = user;
        this.show = show;
        this.bookedSeats = seats;
        this.bookingTime = LocalDateTime.now();
        this.confirmed = false;
        this.totalAmount = calculateTotal();
    }

    private int calculateTotal() {
        return bookedSeats.stream()
                .mapToInt(ShowSeat::getPrice)
                .sum();
    }

    public void confirmBooking() throws Exception {
        if (confirmed) {
            throw new Exception("Booking already confirmed");
        }

        // Mark all ShowSeats as booked
        for (ShowSeat seat : bookedSeats) {
            seat.book();
        }

        this.confirmed = true;
    }

    // Getters
    public int getId() {
        return id;
    }

    public User getUser() {
        return user;
    }

    public Show getShow() {
        return show;
    }

    public List<ShowSeat> getBookedSeats() {
        return bookedSeats;
    }

    public LocalDateTime getBookingTime() {
        return bookingTime;
    }

    public int getTotalAmount() {
        return totalAmount;
    }

    public boolean isConfirmed() {
        return confirmed;
    }
}
