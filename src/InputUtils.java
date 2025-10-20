import java.math.BigDecimal;
import java.util.Scanner;

public class InputUtils {
    public static String readNonEmpty(Scanner sc, String prompt) {
        while (true) {
            System.out.print(prompt);
            String s = sc.nextLine().trim();
            if (!s.isEmpty()) return s;
            System.out.println("Ошибка: пустая строка. Повторите ввод.");
        }
    }

    public static int readPositiveInt(Scanner sc, String prompt) {
        while (true) {
            System.out.print(prompt);
            String s = sc.nextLine().trim();
            try {
                int v = Integer.parseInt(s);
                if (v > 0) return v;
            } catch (NumberFormatException ignored) {}
            System.out.println("Ошибка: нужно целое число > 0.");
        }
    }

    public static BigDecimal readPositiveMoney(Scanner sc, String prompt) {
        while (true) {
            System.out.print(prompt);
            String s = sc.nextLine().trim().replace(',', '.');
            try {
                BigDecimal v = new BigDecimal(s);
                if (v.signum() > 0) return v;
            } catch (Exception ignored) {}
            System.out.println("Ошибка: введите положительное число (цена).");
        }
    }

    public static RoomType readRoomType(Scanner sc) {
        while (true) {
            System.out.print("Тип (1-SINGLE, 2-DOUBLE, 3-SUITE): ");
            String s = sc.nextLine().trim();
            if ("1".equals(s)) return RoomType.SINGLE;
            if ("2".equals(s)) return RoomType.DOUBLE;
            if ("3".equals(s)) return RoomType.SUITE;
            System.out.println("Ошибка: выберите 1, 2 или 3.");
        }
    }
}
