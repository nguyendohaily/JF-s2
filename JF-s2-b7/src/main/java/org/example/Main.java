import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Nhap canh a: ");
        int a = scanner.nextInt();

        System.out.print("Nhap canh b: ");
        int b = scanner.nextInt();

        System.out.print("Nhap canh c: ");
        int c = scanner.nextInt();

        if (a > 0 && b > 0 && c > 0 && (a + b > c) && (a + c > b) && (b + c > a)) {
            if (a == b && b == c) {
                System.out.println("Day la tam giac deu.");
            } else if (a == b || a == c || b == c) {
                System.out.println("Day la tam giac can.");
            } else if ((a * a + b * b == c * c) || (a * a + c * c == b * b) || (b * b + c * c == a * a)) {
                System.out.println("Day la tam giac vuong.");
            } else {
                System.out.println("Day la tam giac thuong.");
            }
        } else {
            System.out.println("Ba canh khong tao thanh tam giac.");
        }

        scanner.close();
    }
}