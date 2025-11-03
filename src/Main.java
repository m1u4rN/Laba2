import java.math.BigDecimal;
import java.util.List;
import java.util.Scanner;

public class Main {

    // Централизованные ограничения (можно менять под задачу)
    private static final int ROOM_MIN = 1;
    private static final int ROOM_MAX = 9999;

    // Цена теперь только целое число
    private static final int PRICE_MIN_INT = 1;
    private static final int PRICE_MAX_INT = 1_000_000;

    private static final int NIGHTS_MIN = 1;
    private static final int NIGHTS_MAX = 60;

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
                        int number = InputUtils.readIntInRange(
                                sc,
                                "Номер комнаты (целое " + ROOM_MIN + "–" + ROOM_MAX + "): ",
                                ROOM_MIN,
                                ROOM_MAX,
                                "Ошибка: номер должен быть целым числом от " + ROOM_MIN + " до " + ROOM_MAX + "."
                        );

                        // Вернули компактный выбор типа номера "как было"
                        RoomType type = InputUtils.readRoomType(sc);

                        // Цена только целое число — читаем int и конвертируем в BigDecimal без копеек
                        int priceInt = InputUtils.readIntInRange(
                                sc,
                                "Цена за ночь (целое " + PRICE_MIN_INT + "–" + PRICE_MAX_INT + "): ",
                                PRICE_MIN_INT,
                                PRICE_MAX_INT,
                                "Ошибка: цена должна быть целым числом от " + PRICE_MIN_INT + " до " + PRICE_MAX_INT + "."
                        );
                        BigDecimal price = new BigDecimal(priceInt);

                        hotel.addRoom(new Room(number, type, price));
                        System.out.println("Добавлено: комната " + number);
                        break;
                    }
                    case "2": {
                        String surname = InputUtils.readNonEmpty(sc, "Фамилия клиента: ");
                        String name = InputUtils.readNonEmpty(sc, "Имя клиента: ");
                        hotel.registerClient(new Client(surname, name));

                        int roomNumber = InputUtils.readIntInRange(
                                sc,
                                "Номер комнаты для брони (" + ROOM_MIN + "–" + ROOM_MAX + "): ",
                                ROOM_MIN,
                                ROOM_MAX,
                                "Ошибка: номер должен быть целым числом от " + ROOM_MIN + " до " + ROOM_MAX + "."
                        );

                        int nights = InputUtils.readIntInRange(
                                sc,
                                "Количество ночей (" + NIGHTS_MIN + "–" + NIGHTS_MAX + "): ",
                                NIGHTS_MIN,
                                NIGHTS_MAX,
                                "Ошибка: количество ночей должно быть целым числом от " + NIGHTS_MIN + " до " + NIGHTS_MAX + "."
                        );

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
