import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Nhap so nguyen (100-999): ");
        int n = scanner.nextInt();

        if (n < 100 || n > 999) {
            System.out.println("So nhap vao khong hop le");
        } else {
            int hundreds = n / 100;
            int tens = (n / 10) % 10;
            int units = n % 10;

            String result = "";

            // 1. Doc hang tram
            switch (hundreds) {
                case 1: result += "Mot tram"; break;
                case 2: result += "Hai tram"; break;
                case 3: result += "Ba tram"; break;
                case 4: result += "Bon tram"; break;
                case 5: result += "Nam tram"; break;
                case 6: result += "Sau tram"; break;
                case 7: result += "Bay tram"; break;
                case 8: result += "Tam tram"; break;
                case 9: result += "Chin tram"; break;
            }

            // 2. Doc hang chuc
            if (tens == 0) {
                if (units != 0) {
                    result += " le";
                }
            } else if (tens == 1) {
                result += " muoi";
            } else {
                switch (tens) {
                    case 2: result += " hai muoi"; break;
                    case 3: result += " ba muoi"; break;
                    case 4: result += " bon muoi"; break;
                    case 5: result += " nam muoi"; break;
                    case 6: result += " sau muoi"; break;
                    case 7: result += " bay muoi"; break;
                    case 8: result += " tam muoi"; break;
                    case 9: result += " chin muoi"; break;
                }
            }

            // 3. Doc hang don vi
            if (units != 0) {
                if (units == 1 && tens >= 2) {
                    result += " mot";
                } else if (units == 5 && tens >= 1) {
                    result += " lam";
                } else {
                    switch (units) {
                        case 1: result += " mot"; break;
                        case 2: result += " hai"; break;
                        case 3: result += " ba"; break;
                        case 4: result += " bon"; break;
                        case 5: result += " nam"; break;
                        case 6: result += " sau"; break;
                        case 7: result += " bay"; break;
                        case 8: result += " tam"; break;
                        case 9: result += " chin"; break;
                    }
                }
            }

            System.out.println(result);
        }

        scanner.close();
    }
}