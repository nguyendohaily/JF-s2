package org.example;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Nhap mot so nguyen: ");
        int n = scanner.nextInt();

        if (n == 0) {
            System.out.println("So khong phai chẵn cung khong phai le");
        } else if (n % 2 == 0) {
            System.out.println("So " + n + " la so chan");
        } else {
            System.out.println("So " + n + " la so le");
        }

        scanner.close();
    }
}