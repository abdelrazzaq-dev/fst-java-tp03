package exercice05;

public class RotationMatrice {
    public static void rotate90ClockwiseInPlace(int[][] m) {
        int n = m.length;

        for (int i = 0; i < n; i++) {
            for (int j = i + 1; j < n; j++) {
                int tmp = m[i][j];
                m[i][j] = m[j][i];
                m[j][i] = tmp;
            }
        }

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n / 2; j++) {
                int tmp = m[i][j];
                m[i][j] = m[i][n - 1 - j];
                m[i][n - 1 - j] = tmp;
            }
        }
    }

    public static void afficher(int[][] m) {
        for (int i = 0; i < m.length; i++) {
            for (int j = 0; j < m[i].length; j++) {
                System.out.print(m[i][j] + " ");
            }
            System.out.println();
        }
    }

    public static void main(String[] args) {
        int[][] m = {
                { 1, 2, 3, 4 },
                { 5, 6, 7, 8 },
                { 9, 10, 11, 12 },
                { 13, 14, 15, 16 }
        };

        System.out.println("Avant:");
        afficher(m);

        rotate90ClockwiseInPlace(m);

        System.out.println("\nAprès rotation 90° horaire:");
        afficher(m);
    }
}
