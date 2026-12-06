import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Nhap so nguyen duong N: ");
        int n = scanner.nextInt();

        if (n <= 0) {
            System.out.println("So nhap vao khong hop le");
        } else {
            System.out.print("Cac so Happy tu 1 den " + n + " la: ");

            for (int i = 1; i <= n; i++) {
                int current = i;

                // Lap lai cho den khi ve 1 (so Happy) hoac roi vao vong lap bat dau tu 4
                while (current != 1 && current != 4) {
                    int sum = 0;
                    while (current > 0) {
                        int digit = current % 10;
                        sum += digit * digit;
                        current = current / 10;
                    }
                    current = sum;
                }

                if (current == 1) {
                    System.out.print(i + " ");
                }
            }
            System.out.println();
        }

        scanner.close();
    }
}