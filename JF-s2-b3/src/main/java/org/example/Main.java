package org.example;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Nhap so nguyen duong N: ");
        int n = scanner.nextInt();

        if (n <= 0) {
            System.out.println("So nhap vao khong hop le");
        } else {
            int sum = 0;
            for (int i = 1; i <= n; i++) {
                sum += i;
            }
            System.out.println("Tong cac so tu 1 den " + n + " la: " + sum);
        }

        scanner.close();
    }
}