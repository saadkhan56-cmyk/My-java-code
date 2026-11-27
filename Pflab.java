import java.util.*;

public class Pflab {

    public static void printMatrix(int n) {
        Random rand = new Random();

        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= n; j++) {
                System.out.print(rand.nextInt(2) + " ");
            }
            System.out.println();
        }
    }

    public static void main(String[] args) {
        System.out.println("enter number of rows");
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        printMatrix(n);
    }
}
