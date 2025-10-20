import java.math.BigDecimal;

public class Room {
    private int number;
    private RoomType type;
    private BigDecimal pricePerNight;
    private boolean occupied; // true = занята

    public Room(int number, RoomType type, BigDecimal pricePerNight) {
        this.number = number;
        this.type = type;
        this.pricePerNight = pricePerNight;
        this.occupied = false;
    }

    public int getNumber() { return number; }
    public RoomType getType() { return type; }
    public BigDecimal getPricePerNight() { return pricePerNight; }
    public boolean isOccupied() { return occupied; }

    public void setOccupied(boolean occupied) { this.occupied = occupied; }

    @Override
    public String toString() {
        return "Room{" + number + ", " + type + ", " + pricePerNight + ", occupied=" + occupied + "}";
    }
}
