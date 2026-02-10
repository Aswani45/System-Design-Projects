package BookMyShow.Entity;

import BookMyShow.Enums.SeatStatus;

public class ShowSeat {
    private int id;
    private Seat seat;
    private SeatStatus status;
    private int price;
    private String lockedByUserId;
    private long lockExpiryTime;

    public ShowSeat(int id, Seat seat, SeatStatus status, int basePrice) {
        this.id = id;
        this.seat = seat;
        this.status = status;
        this.price = seat.getSeatType().calculatePrice(basePrice);
        this.lockedByUserId = null;
        this.lockExpiryTime = 0;
    }

    public boolean isAvailable() {
        // Check if lock expired
        if (status == SeatStatus.LOCKED && System.currentTimeMillis() > lockExpiryTime) {
            status = SeatStatus.AVAILABLE;
            lockedByUserId = null;
        }
        return status == SeatStatus.AVAILABLE;
    }

    public void lock(String userId, long lockDurationMs) throws Exception {
        if (!isAvailable()) {
            throw new Exception("Seat is not available for locking");
        }
        this.status = SeatStatus.LOCKED;
        this.lockedByUserId = userId;
        this.lockExpiryTime = System.currentTimeMillis() + lockDurationMs;
    }

    public void book() throws Exception {
        if (status != SeatStatus.LOCKED) {
            throw new Exception("Seat must be locked before booking");
        }
        this.status = SeatStatus.BOOKED;
        this.lockedByUserId = null;
        this.lockExpiryTime = 0;
    }

    public void release() {
        this.status = SeatStatus.AVAILABLE;
        this.lockedByUserId = null;
        this.lockExpiryTime = 0;
    }

    public boolean isLockedBy(String userId) {
        return status == SeatStatus.LOCKED &&
                lockedByUserId != null &&
                lockedByUserId.equals(userId) &&
                System.currentTimeMillis() <= lockExpiryTime;
    }

    // Getters
    public int getId() {
        return id;
    }

    public Seat getSeat() {
        return seat;
    }


    public SeatStatus getStatus() {
        return status;
    }

    public int getPrice() {
        return price;
    }

    public String getLockedByUserId() {
        return lockedByUserId;
    }
}