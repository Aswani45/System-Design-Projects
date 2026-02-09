package BookMyShow.Entity;

import java.util.List;

public class Cinema {
    Address address;
    List<Screen> screens;

    public Cinema(Address address, List<Screen> screens) {
        this.address = address;
        this.screens = screens;
    }
}
