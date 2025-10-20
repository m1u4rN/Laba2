import java.math.BigDecimal;
import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Hotel hotel = Hotel.getInstance();
        try (hotel) { // гарантируем вызов close() в конце
            Scanner sc = new Scanner(System.in);

            while (true) {
                System.out.println("\n=== Гостиница ===");
                System.out.println("1. Ввод информации о номерах");
                System.out.println("2. Регистрация клиента и заказ номера");
                System.out.println("3. Показать список свободных номеров");
                System.out.println("4. Вывод стоимости проживания по фамилии");
                System.out.println("0. Выход");
                System.out.print("Выбор: ");

                String choice = sc.nextLine().trim();
                switch (choice) {
                    case "1": {
                        int number = InputUtils.readPositiveInt(sc, "Номер комнаты (целое > 0): ");
                        RoomType type = InputUtils.readRoomType(sc);
                        BigDecimal price = InputUtils.readPositiveMoney(sc, "Цена за ночь: ");
                        hotel.addRoom(new Room(number, type, price));
                        System.out.println("Добавлено: комната " + number);
                        break;
                    }
                    case "2": {
                        String surname = InputUtils.readNonEmpty(sc, "Фамилия клиента: ");
                        String name = InputUtils.readNonEmpty(sc, "Имя клиента: ");
                        hotel.registerClient(new Client(surname, name));

                        int roomNumber = InputUtils.readPositiveInt(sc, "Номер комнаты для брони: ");
                        int nights = InputUtils.readPositiveInt(sc, "Количество ночей: ");

                        boolean ok = hotel.book(surname, roomNumber, nights);
                        if (!ok) {
                            // По ТЗ: при попытке заказа занятого номера — предупреждение.
                            // Здесь также предупреждаем, если клиент/комната не найдены.
                            System.out.println("Бронь не выполнена: комната занята или данные неверны.");
                        } else {
                            System.out.println("Бронь подтверждена.");
                        }
                        break;
                    }
                    case "3": {
                        List<Room> free = hotel.vacantRooms();
                        if (free.isEmpty()) {
                            System.out.println("Свободных номеров нет.");
                        } else {
                            System.out.println("Свободные номера:");
                            for (Room r : free) System.out.println("  " + r);
                        }
                        break;
                    }
                    case "4": {
                        String s = InputUtils.readNonEmpty(sc, "Фамилия клиента: ");
                        var cost = hotel.costByClientSurname(s);
                        if (cost.isPresent()) {
                            System.out.println("Стоимость проживания: " + cost.get());
                        } else {
                            System.out.println("Бронь для клиента с такой фамилией не найдена.");
                        }
                        break;
                    }
                    case "0":
                        System.out.println("Выход...");
                        return;
                    default:
                        System.out.println("Неверный пункт. Повторите выбор.");
                }
            }
        }
    }
}
