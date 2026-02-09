package BookMyShow.Entity;

public class Show {

    int id;
    String movieName;
    Screen screen;
    int startTime;
    int endTime;

    public Show(int id, String movieName, Screen screen, int startTime, int endTime) {
        this.id = id;
        this.movieName = movieName;
        this.screen = screen;
        this.startTime = startTime;
        this.endTime = endTime;
    }
}
