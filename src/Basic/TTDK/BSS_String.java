package Basic.TTDK;

public class BSS_String {
    public static boolean isSameIgnoreCase(String a, String b){
        if (a==null ||b==null){
            return false;
        }
        return a.equalsIgnoreCase(b);
    }
    public static void main(String[] args) {
        String a = "hello"; String b = "hello";
        System.out.println(a == b); //true
        String c = new String("hello");
        System.out.println(a == c); // false
// ket qua khac nhau vi a va b  cùng một trỏ vào cùng 1 chỗ String pool
// Vì c là object mới trong Heap

        System.out.println(a.equals(b)); //True
        System.out.println(a.equals(c));// true
    //ket qua nhat quan quan == để so sánh địa chỉ, còn .equals(a) dùng để so sánh nội dung chuỗi
        String s = null;
        //System.out.println(s.equals("hello"));
        // lỗi NullPointerException
        System.out.println("hello".equals(s));
        // false
        // Không bị lỗi vì "hello" không null
        System.out.println(isSameIgnoreCase("Hello", "hello"));
        // true

        System.out.println(isSameIgnoreCase(null, "hello"));
        // false


    }
}
