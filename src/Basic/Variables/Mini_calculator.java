package Basic.Variables;

public class Mini_calculator {
    public static long safeAdd(int a, int b) {
        return (long)a + b;
    }
    public static double safeDivide(int a, int b) {
        if (b == 0) {
            System.out.println("khoong thee chia");
            return 0;
        }
        return (double)a / b;
    }
    public static double roundTo( double value, int decimals) {
        double factor = Math.pow(10, decimals);
        return Math.round(value * factor) / factor;
    }
    public static void main(String[] args) {
        var max = Integer.MAX_VALUE;
        var resultAdd = safeAdd(max, 1);

        System.out.println("safeAdd: " + resultAdd);

        // chia cho 0
        var resultDivide = safeDivide(10, 0);

        System.out.println("safeDivide: " + resultDivide);

        // làm tròn
        var resultRound = roundTo(2.345, 2);

        System.out.println("roundTo: " + resultRound);

    }
}
