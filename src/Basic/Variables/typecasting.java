package Basic.Variables;

public class typecasting {
    public static void main(String[] arg) {
        int totalScore = 847, maxScore = 1000;
//        double pct = totalScore/ maxScore *100;
        double pct = (double) totalScore / maxScore*100;
        System.out.println("The temperature is " + pct);
        // neu ko cast truoc khi chia thi may tinh chi lay phan nguyen vi the nen ep kieu 1 trog 2 so de duoc ket qua dung nhat
        double gpa =3.75; int rounded = (int)(gpa+0.5);
        System.out.println("Orginal GPI " + gpa);
        System.out.println("Rounded GPI " + rounded);
        double a = 3.4,  b = 3.5, c = 3.6;
        System.out.println("A = " + a);
        System.out.println("A = " + Math.round(a));

        System.out.println("B = " + b);
        System.out.println("B = " + Math.round(b));

        System.out.println("C = " + c);
        System.out.println("C = " + Math.round(c));
    }
}
