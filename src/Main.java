import java.util.Arrays;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        InsertionSort sorting = new InsertionSort();

        System.out.print("Cantidad de temperaturas: ");
        int n = sc.nextInt();

        double[] arr = new double[n];

        for (int i = 0; i < n; i++) {
            System.out.print("Temperatura " + (i + 1) + ": ");
            arr[i] = sc.nextDouble();
        }

        double[] original = new double[n];
        for (int i = 0; i < n; i++) {
            original[i] = arr[i];
        }

        System.out.println("Original array");
        System.out.println(Arrays.toString(original));

        sorting.sort(arr);

        double min = arr[0];
        double max = arr[n - 1];
        double rango = max - min;

        System.out.println("Min: " + min);
        System.out.println("Max: " + max);
        System.out.println("Rango: " + rango);

        System.out.println("Top 3 altas:");
        for (int i = n - 1; i >= n - 3 && i >= 0; i--) {
            System.out.println(arr[i]);
        }

        System.out.println("Top 3 bajas:");
        for (int i = 0; i < 3 && i < n; i++) {
            System.out.println(arr[i]);
        }
    }
}
