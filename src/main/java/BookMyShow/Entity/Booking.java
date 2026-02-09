package BookMyShow.Entity;

import java.util.List;


public class Booking {
    int id;
    User user;
    Show show;
    List<Seat> seats;

    public Booking(int id, User user, Show show, List<Seat> seats) {
        this.id = id;
        this.user = user;
        this.show = show;
        this.seats = seats;
    }
}
