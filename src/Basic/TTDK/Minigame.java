package Basic.TTDK;

import java.util.Scanner;

public class Minigame {
    public static boolean checkGuess(int guess, int secret){
        if ( guess> secret ) {
            System.out.println("Qua lon");
            return false;
        }
        else if (guess<secret) {
            System.out.println("Qua nho");
            return false;
        }
        else { System.out.println("Chinh xac");
            return true;
        }
    }
    public static void main(String[] args) {
        int secret = (int)(Math.random()*100)+1;
        Scanner sc = new Scanner(System.in);
        int attempts =0;
        boolean guessed = false;
        while (guessed == false && attempts < 10) {
            System.out.println("nhap so du doan tu 1-100: ");
            int guess = sc.nextInt();
            attempts++;
            guessed= checkGuess(guess, secret);
        }
        if (guessed == true) {
            System.out.println(" ban doan dung sau"+ attempts+ "lan");
        }
        else {
            System.out.println(" ban da het luoc");
            System.out.println(" so do la :"+secret);

        }
        sc.close();
    }
}