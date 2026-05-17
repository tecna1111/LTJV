package Basic.TTDK;

import java.util.Scanner;

public class XLHL {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println(" Nhap so diem : ");
        double score = sc.nextDouble();
        {
            if (score <0 || score > 10) {
                System.out.println("so diem kkhong hop le");
            }
            else {
                 /* (score >=9 ){
                    System.out.println("XS");
                }
                else if  (score >=8 ){
                    System.out.println("HSG");
                }
                else if  (score >=6.5 ){
                    System.out.println("HSK");
                }
                else {
                    System.out.println("HSTB");
                }
                if (score )

            }*/

            /* if (score >= 9 && score <= 10) {
                System.out.println("XS");}
            else if (score >= 8 && score < 9) {
                System.out.println("HSG");
            }
            else if (score >= 6.5 && score < 8) {
                System.out.println("HSK");
            }
            else if (score >= 5 && score < 6.5) {
                System.out.println("HSTB");
            }
            else if (score >= 0 && score < 5) {
                System.out.println("HSTY");
            }
            else {
                System.out.println("So diem khong hop le");

            }*/
                int lv = (int) Math.floor(score);
                String xepLoai = switch (lv) {
                    case 10, 9 -> "xs";
                    case 8 -> "hsg";
                    case 7 -> (score >= 6.5) ? "Kha" : "Tb";
                    case 6 -> (score >= 6.5) ? "Kha" : "Tb";
                    case 5 -> "Tb";
                    default -> "yeu";
                };
                System.out.println("Xep loai : " + xepLoai);
            };

        } sc.close();
// if-else dễ đọc hơn trong bài này vì xét trực tiếp theo khoảng điểm. switch dễ mắc lỗi hơn nếu không thực hiện ép kiểu từ double sang int trước khi xử lý
    }
}
