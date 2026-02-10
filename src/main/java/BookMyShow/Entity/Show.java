package BookMyShow.Entity;
import BookMyShow.Enums.SeatStatus;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;


public class Show {
    private int id;
    private String movieName;
    private Screen screen;
    private LocalDateTime startTime;
    private LocalDateTime endTime;
    private int basePrice;
    private List<ShowSeat> showSeats;

    public Show(int id, String movieName, Screen screen, LocalDateTime startTime, LocalDateTime endTime, int basePrice) {
        this.id = id;
        this.movieName = movieName;
        this.screen = screen;
        this.startTime = startTime;
        this.endTime = endTime;
        this.basePrice = basePrice;
        this.showSeats = initializeShowSeats();
    }

    private List<ShowSeat> initializeShowSeats() {
        List<ShowSeat> seats = new ArrayList<>();
        int showSeatId = 1;
        for (Seat seat : screen.getSeats()) {
            seats.add(new ShowSeat(showSeatId++, seat, SeatStatus.AVAILABLE , 100));
        }
        return seats;
    }

    public List<ShowSeat> getAvailableSeats() {
        return showSeats.stream()
                .filter(ShowSeat::isAvailable)
                .collect(Collectors.toList());
    }

    public ShowSeat getShowSeatBySeatId(int seatId) throws Exception {
        return showSeats.stream()
                .filter(ss -> ss.getSeat().getId() == seatId)
                .findFirst()
                .orElseThrow(() -> new Exception("Seat not found in this show"));
    }

    // Getters
    public int getId() {
        return id;
    }

    public String getMovieName() {
        return movieName;
    }

    public Screen getScreen() {
        return screen;
    }

    public LocalDateTime getStartTime() {
        return startTime;
    }

    public LocalDateTime getEndTime() {
        return endTime;
    }

    public int getBasePrice() {
        return basePrice;
    }

    public List<ShowSeat> getShowSeats() {
        return showSeats;
    }
}
