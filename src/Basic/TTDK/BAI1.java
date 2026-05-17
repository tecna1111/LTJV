package Basic.TTDK;
public class BAI1 {
    public static void main(String[] args) {
        System.out.println(10/3);
        System.out.println(10.0/3);
        //  Vi khi dung 10/3 java mac dinh la int nen chi lay phan nguyen, con 10.0 theo kieu double java se hieu muon kq la so thuc
        int x=5;
        System.out.println(x++);
        System.out.println(x);
        //Dùng rồi mới tăng nên khi in X sẽ được kết quả 6
        int y=5;
        System.out.println(++y);
        System.out.println(y);
        // Tăng rồi mới tiến hành in nên khi ++y in ra 6
        System.out.println(7%3);
        System.out.println(-7%3);
        System.out.println(7%-3);
        // => ket qua cua chia % se phu thuoc vao so bi chia dung truoc %
        boolean a = true; // false;
        System.out.println(a && (1/0>0));
        // co lỗi vì đây là toán tử và đk của nó là cả 2 đều đúng nên khi vế 1 đã đúng nó sẽ xét tới vế hai và vế hai thi ko xác định . nên sẽ báo lỗi


    }
}
