import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.Locale;
import java.util.Scanner;

public final class InputUtils {
    private InputUtils() {}

    /**
     * Читает непустую строку.
     */
    public static String readNonEmpty(Scanner sc, String prompt) {
        while (true) {
            System.out.print(prompt);
            String s = sc.nextLine().trim();
            if (!s.isEmpty()) return s;
            System.out.println("Ошибка: значение не может быть пустым. Повторите ввод.");
        }
    }

    /**
     * Универсальный метод: читает целое число в диапазоне [min, max].
     * Показывает понятное сообщение об ошибке, если ввод некорректен.
     */
    public static int readIntInRange(Scanner sc, String prompt, int min, int max, String errorMessage) {
        while (true) {
            System.out.print(prompt);
            String raw = sc.nextLine().trim();
            try {
                int value = Integer.parseInt(raw);
                if (value < min || value > max) {
                    System.out.println(errorMessage);
                    continue;
                }
                return value;
            } catch (NumberFormatException e) {
                System.out.println("Ошибка: нужно ввести целое число. Повторите ввод.");
            }
        }
    }

    /**
     * Обёртка: положительное целое (>0). Сохранено для совместимости.
     */
    public static int readPositiveInt(Scanner sc, String prompt) {
        return readIntInRange(sc, prompt, 1, Integer.MAX_VALUE, "Ошибка: число должно быть > 0.");
    }

    /**
     * Денежное значение BigDecimal в диапазоне [min, max].
     * (Оставлено для совместимости — теперь цена читается как целое число в Main.)
     */
    public static BigDecimal readMoneyInRange(Scanner sc, String prompt, BigDecimal min, BigDecimal max, String errorMessage) {
        while (true) {
            System.out.print(prompt);
            String raw = sc.nextLine().trim();
            raw = raw.replace(',', '.'); // поддержка "123,45"
            try {
                BigDecimal value = new BigDecimal(raw).setScale(2, RoundingMode.HALF_UP);
                if (value.compareTo(min) < 0 || value.compareTo(max) > 0) {
                    System.out.println(errorMessage);
                    continue;
                }
                return value;
            } catch (NumberFormatException | ArithmeticException e) {
                System.out.println("Ошибка: введите корректное число (например, 1999.99). Повторите ввод.");
            }
        }
    }

    /**
     * Обёртка: положительные деньги (>0). Сохранено для совместимости.
     */
    public static BigDecimal readPositiveMoney(Scanner sc, String prompt) {
        return readMoneyInRange(sc, prompt, new BigDecimal("0.01"), new BigDecimal("9999999999.99"),
                "Ошибка: цена должна быть > 0.");
    }

    /**
     * Выбор типа комнаты — компактный, "как было":
     * одна строка, разрешаем ввод цифрой (1/2/3) или названием (SINGLE/DOUBLE/SUITE).
     */
    public static RoomType readRoomType(Scanner sc) {
        while (true) {
            System.out.print("Тип номера (1 — SINGLE, 2 — DOUBLE, 3 — SUITE): ");
            String s = sc.nextLine().trim();

            // Цифровой выбор
            if (s.equals("1")) return RoomType.SINGLE;
            if (s.equals("2")) return RoomType.DOUBLE;
            if (s.equals("3")) return RoomType.SUITE;

            // Текстовый выбор
            String up = s.toUpperCase(Locale.ROOT);
            try {
                return RoomType.valueOf(up);
            } catch (IllegalArgumentException e) {
                System.out.println("Ошибка: выберите 1, 2, 3 или введите SINGLE/DOUBLE/SUITE. Повторите ввод.");
            }
        }
    }
}
