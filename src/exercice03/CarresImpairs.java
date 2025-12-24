package exercice03;

import java.util.Scanner;

public class CarresImpairs {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Combien de valeurs: ");
        int n = scanner.nextInt();

        int[] carres = new int[n];

        for (int i = 0; i < n; i++) {
            int impair = (i * 2) + 1;
            carres[i] = (int) Math.pow(impair, 2);
        }

        for (int i = 0; i < n; i++) {
            int impair = (i * 2) + 1;
            System.out.println(impair + " a pour carre " + carres[i] + " ");
        }

        scanner.close();
    }
}
