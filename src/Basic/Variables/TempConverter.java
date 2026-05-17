package Basic.Variables;

import java.util.Scanner;

public class TempConverter {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Nhap nhiet do Celsius: ");
        double celsius = sc.nextDouble();
        if ( celsius < -273.15) {
            System.out.println("Nhiet do Fahrenheit KHÔNG HỢP LỆ ");
            return;
        }

        double F = celsius * 9/5 + 32;
        System.out.println("Fahrenheit: "+ F);
        //int result = 9/5; chỉ nhận phần nguyên là số 1
        double result = (double) 9/5;
        System.out.println("result: "+result);
        double k = celsius + 273.15;
        System.out.println("Kelvin: "+ k);
        sc.close();
    }
}
