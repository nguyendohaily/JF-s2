package org.example;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int age = 0;

        do {
            System.out.print("Nhap tuoi cua ban: ");

            if (scanner.hasNextInt()) {
                age = scanner.nextInt();
                if (age <= 0) {
                    System.out.println("Vui long nhap vao mot so nguyen va lon hon 0");
                }
            } else {
                System.out.println("Vui long nhap vao mot so nguyen va lon hon 0");
                scanner.next(); // Xoa du lieu nhap sai (chuoi ky tu) de tranh lap vo han
            }
        } while (age <= 0);

        System.out.println("Tuoi cua ban la " + age + "!");
        scanner.close();
    }
}