import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Nhap so nguyen N: ");
        int n = scanner.nextInt();

        if (n < 0) {
            n = -n;
        }

        int sum = 0;
        while (n > 0) {
            int digit = n % 10; // Lay chu so cuoi cung
            sum += digit;
            n = n / 10;         // Bo chu so cuoi cung
        }

        System.out.println("Tong cac chu so la: " + sum);

        scanner.close();
    }
}