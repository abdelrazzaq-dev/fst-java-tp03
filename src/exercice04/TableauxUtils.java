package exercice04;

public class TableauxUtils {
    public static void affiche(double[][] t) {
        for (int i = 0; i < t.length; i++) {
            for (int j = 0; j < t[i].length; j++) {
                System.out.printf("%.2f ", t[i][j]);
            }
            System.out.println();
        }
    }

    public static boolean regulier(double[][] t) {
        if (t.length == 0)
            return true;

        int firstRowLength = t[0].length;

        for (int i = 1; i < t.length; i++) {
            if (t[i].length != firstRowLength)
                return false;
        }

        return true;
    }

    public static double[] sommeLignes(double[][] t) {
        double[] sommes = new double[t.length];

        for (int i = 0; i < t.length; i++) {
            for (int j = 0; j < t[i].length; j++) {
                sommes[i] += t[i][j];
            }
        }

        return sommes;
    }

    public static double[][] somme(double[][] t1, double[][] t2) {
        if (!regulier(t1) || !regulier(t2))
            return null;

        if (t1.length != t2.length || t1[0].length != t2[0].length)
            return null;

        double[][] result = new double[t1.length][t1[0].length];

        for (int i = 0; i < t1.length; i++) {
            for (int j = 0; j < t1[i].length; j++) {
                result[i][j] = t1[i][j] + t2[i][j];
            }
        }

        return result;
    }

    public static void main(String[] args) {
        double[][] t1 = {
                { 1.5, 2.5, 3.5 },
                { 4.0, 5.0, 6.0 }
        };

        double[][] t2 = {
                { 1.0, 1.0, 1.0 },
                { 2.0, 2.0, 2.0 }
        };

        System.out.println("Affichage de t1:");
        affiche(t1);

        System.out.println("\nT1 est régulier? " + regulier(t1));

        System.out.println("\nSomme des lignes de t1:");
        double[] sums = sommeLignes(t1);
        for (double sum : sums) {
            System.out.println(sum);
        }

        System.out.println("\nSomme de t1 + t2:");
        double[][] result = somme(t1, t2);
        affiche(result);
    }
}
