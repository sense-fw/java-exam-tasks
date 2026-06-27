import java.util.*;

public class LogicGame {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Random random = new Random();

        // загаданный код (4 числа от 0 до 9)
        List<Integer> secret = new ArrayList<>();
        for (int i = 0; i < 4; i++) {
            secret.add(random.nextInt(10));
        }

        int attempts = 20;

        System.out.println("Загадано 4 числа (0-9). На отгадывание есть 20 попыток");

        while (attempts > 0) {

            System.out.println("\nВведите 4 числа: ");

            List<Integer> user = new ArrayList<>();

            for (int i = 0; i < 4; i++) {
                user.add(scanner.nextInt());
            }

            // считаем совпадения (по значению, без учёта позиций)
            List<Integer> tempSecret = new ArrayList<>(secret);
            int matches = 0;

            for (int num : user) {
                if (tempSecret.contains(num)) {
                    matches++;
                    tempSecret.remove(Integer.valueOf(num)); // без дубликатов
                }
            }

            attempts--;

            if (matches == 4) {
                System.out.println("Код угадан!");
                break;
            } else {
                System.out.println("Совпадений: " + matches);
                System.out.println("Осталось попыток: " + attempts);
            }

            if (attempts == 0) {
                System.out.println("\nПопытки закончились. Код был: " + secret);
            }
        }
        scanner.close();
    }
}
