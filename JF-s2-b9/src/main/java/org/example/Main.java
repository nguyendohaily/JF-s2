import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int n = 0;

        // 1. Nhap so nguyen duong N, nhap sai thi bat nhap lai
        do {
            System.out.print("Nhap so nguyen duong N: ");
            if (scanner.hasNextInt()) {
                n = scanner.nextInt();
                if (n <= 0) {
                    System.out.println("So nhap vao khong hop le");
                }
            } else {
                System.out.println("So nhap vao khong hop le");
                scanner.next();
            }
        } while (n <= 0);

        System.out.print("Cac so Armstrong tu 0 den " + n + " la: ");

        // 2. Duyet tung so i tu 0 den N
        for (int i = 0; i <= n; i++) {
            // Truong hop dac biet i = 0 co 1 chu so (0^1 = 0)
            if (i == 0) {
                System.out.print(0 + " ");
                continue;
            }

            // Dem so chu so k cua i
            int temp = i;
            int k = 0;
            while (temp > 0) {
                k++;
                temp = temp / 10;
            }

            // Tinh tong luy thua bac k cua tung chu so
            temp = i;
            int sum = 0;
            while (temp > 0) {
                int digit = temp % 10;

                // Tinh digit mu k bang vong lap for
                int power = 1;
                for (int j = 1; j <= k; j++) {
                    power = power * digit;
                }

                sum += power;
                temp = temp / 10;
            }

            // So sanh tong voi so ban dau i
            if (sum == i) {
                System.out.print(i + " ");
            }
        }

        System.out.println();
        scanner.close();
    }
}