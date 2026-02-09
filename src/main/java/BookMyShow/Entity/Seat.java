package BookMyShow.Entity;

import BookMyShow.Enums.SeatType;

public class Seat {
    int id ;
    private SeatType seatType;
    private int seatNumber;

    public Seat(int id, SeatType seatType, int seatNumber) {
        this.id = id;
        this.seatType = seatType;
        this.seatNumber = seatNumber;
    }

}
