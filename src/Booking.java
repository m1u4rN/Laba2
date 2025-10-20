import java.math.BigDecimal;

public class Booking {
    private Client client;
    private Room room;
    private int nights;

    public Booking(Client client, Room room, int nights) {
        this.client = client;
        this.room = room;
        this.nights = nights;
    }

    public Client getClient() { return client; }
    public Room getRoom() { return room; }
    public int getNights() { return nights; }

    public BigDecimal totalCost() {
        return room.getPricePerNight().multiply(BigDecimal.valueOf(nights));
    }
}
