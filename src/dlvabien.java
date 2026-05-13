import java.sql.SQLOutput;
import java.util.Scanner;

public class dlvabien {
    static void main(String[] args) {
        // BT1
//      byte b = 200 ; vuot qua gia tri -127 den 128
        byte p =100 ;
        short s = 1000 ;
        int i = 2000000 ;
   //   long l = 9999999999; khi ko có hậu tố L mặc định là kiểu int và số này thì bị vượt quá giá trị
        long l = 9999999999L;
       //float f = 3.14 ; sai vì java luôn hiểu số thập phân là db
        float f = 3.14f;
        double d = 11.1;
        char c = 'B';
        boolean bool = true;

       System.out.println("byte = "+ p );
        System.out.println("short ="+ s);
        System.out.println("int = "+ i);
        System.out.println("long ="+ l);
        System.out.println("float = "+ f);
        System.out.println("double = "+ d);
        System.out.println("char = "+ c);
        System.out.println("bool = "+ bool);

        //BT2
        System.out.println(Integer.MAX_VALUE);
        System.out.println(Integer.MIN_VALUE);
        System.out.println(Long.MAX_VALUE);
        int max= Integer.MAX_VALUE;
        System.out.println("max+1 ="+ (max + 1));
        // Ket qua overflow tro thanh gia tri min
        byte b = 127; b++; // xảy ra overflow ko gây lỗi nhma sẽ quay lại vòng giá trị là số min
        System.out.println(b);
        double D= 0.1+0.2;
        System.out.println(D);
        // Vì 0.1 và 0.2 không biểu diễn chính xác trong hệ nhị phân nên khi cộng bị sai số.
        System.out.println(Math.round((0.1 + 0.2) * 10) / 10.0);

    }
}
