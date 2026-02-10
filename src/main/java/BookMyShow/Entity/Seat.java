package BookMyShow.Entity;

import BookMyShow.Enums.SeatType;

import java.util.Objects;

public class Seat {
    private int id;
    private SeatType seatType;
    private int seatNumber;

    public Seat(int id, SeatType seatType, int seatNumber) {
        this.id = id;
        this.seatType = seatType;
        this.seatNumber = seatNumber;
    }

    public int getId() {
        return id;
    }

    public SeatType getSeatType() {
        return seatType;
    }

    public int getSeatNumber() {
        return seatNumber;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Seat seat = (Seat) o;
        return id == seat.id;
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }
}
