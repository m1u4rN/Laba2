import java.io.PrintWriter;
import java.math.BigDecimal;
import java.util.*;

public class Hotel implements AutoCloseable {
    private static volatile Hotel instance;

    private final List<Room> rooms = new ArrayList<>();
    private final List<Client> clients = new ArrayList<>();
    private final List<Booking> bookings = new ArrayList<>();

    // Пример ресурса, чтобы было что "закрывать":
    private PrintWriter log;

    private Hotel() {
        try {
            log = new PrintWriter("hotel.log");
            log.println("Hotel started");
            log.flush();
        } catch (Exception e) {
            log = null;
        }
    }

    public static Hotel getInstance() {
        if (instance == null) {
            synchronized (Hotel.class) {
                if (instance == null) {
                    instance = new Hotel();
                }
            }
        }
        return instance;
    }

    public void addRoom(Room r) {
        rooms.add(r);
        if (log != null) { log.println("addRoom: " + r); log.flush(); }
    }

    public void registerClient(Client c) {
        clients.add(c);
        if (log != null) { log.println("registerClient: " + c); log.flush(); }
    }

    public boolean book(String clientSurname, int roomNumber, int nights) {
        Client client = findClientBySurname(clientSurname);
        if (client == null) return false;

        Room room = findRoomByNumber(roomNumber);
        if (room == null) return false;

        if (room.isOccupied()) return false;

        room.setOccupied(true);
        bookings.add(new Booking(client, room, nights));
        if (log != null) { log.println("book: " + client + " -> " + roomNumber + " for " + nights + " nights"); log.flush(); }
        return true;
    }

    public List<Room> vacantRooms() {
        List<Room> res = new ArrayList<>();
        for (Room r : rooms) if (!r.isOccupied()) res.add(r);
        return res;
    }

    public Optional<BigDecimal> costByClientSurname(String surname) {
        for (Booking b : bookings) {
            if (b.getClient().getSurname().equalsIgnoreCase(surname)) {
                return Optional.of(b.totalCost());
            }
        }
        return Optional.empty();
    }

    public Client findClientBySurname(String surname) {
        for (Client c : clients) {
            if (c.getSurname().equalsIgnoreCase(surname)) return c;
        }
        return null;
    }

    public Room findRoomByNumber(int number) {
        for (Room r : rooms) if (r.getNumber() == number) return r;
        return null;
    }

    @Override
    public void close() {
        if (log != null) {
            log.println("Hotel closed");
            log.flush();
            log.close();
            log = null;
        }
    }

    @Deprecated(forRemoval = true) // учебный «деструктор» для формального соответствия ТЗ
    @Override
    protected void finalize() throws Throwable {
        try {
            close(); // на случай, если забыли
        } finally {
            super.finalize();
        }
    }
}
