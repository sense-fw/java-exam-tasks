// Вариант 8

import java.util.Scanner;

public class Triangle {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.print("Введите длину первой стороны: ");
        double a = scanner.nextDouble();

        System.out.print("Введите длину второй стороны: ");
        double b = scanner.nextDouble();

        System.out.print("Введите длину третьей стороны: ");
        double c = scanner.nextDouble();

        if (a + b > c && a + c > b && b + c > a) {
            double angleA = Math.toDegrees(Math.acos(
                    (b * b + c * c - a * a) / (2 * b * c)
            ));

            double angleB = Math.toDegrees(Math.acos(
                    (a * a + c * c - b * b) / (2 * a * c)
            ));

            double angleC = Math.toDegrees(Math.acos(
                    (a * a + b * b - c * c) / (2 * a * b)
            ));

            double minAngle = Math.min(angleA, Math.min(angleB, angleC));
            double maxOuterAngle = 180 - minAngle;
            System.out.println("Треугольник существует");
            System.out.printf("Наибольший внешний угол равен %.2f°%n", maxOuterAngle);
        } else {
            System.out.println("Из данных сторон нельзя составить треугольник");
        }
        scanner.close();
    }
}
