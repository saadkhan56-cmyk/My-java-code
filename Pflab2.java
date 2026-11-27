import java.util.*;

public class Pflab2 {

    // Prints k stars on one line
    public static void printStars(int k) {
        if (k == 0) return;
        System.out.print("* ");
        printStars(k - 1);
    }

    // Prints k spaces
    public static void printSpaces(int k) {
        if (k == 0) return;
        System.out.print(" ");
        printSpaces(k - 1);
    }

    // Pattern 1: centered pyramid
    public static void pyramid(int row, int n) {
        if (row > n) return;
        printSpaces(n - row);
        printStars(row);
        System.out.println();
        pyramid(row + 1, n);
    }

    // Pattern 2: right-aligned triangle
    public static void rightTriangle(int row, int n) {
        if (row > n) return;
        printSpaces(2 * (n - row));          // each star is 2 characters wide ("* ")
        printStars(row);
        System.out.println();
        rightTriangle(row + 1, n);
    }

    // Pattern 3: left-aligned triangle (growing)
    public static void leftTriangle(int row, int n) {
        if (row > n) return;
        printStars(row);
        System.out.println();
        leftTriangle(row + 1, n);
    }

    // Pattern 4: left-aligned triangle (shrinking)
    public static void shrinking(int k) {
        if (k == 0) return;
        printStars(k);
        System.out.println();
        shrinking(k - 1);
    }

    // a) Reverse the digits: print the last digit FIRST, then recurse
    public static void reverse(int n) {
        if (n == 0) return;
        System.out.print(n % 10);
        reverse(n / 10);
    }

    // b) Decimal to binary: go down FIRST, then print while coming back up
    public static void toBinary(int n) {
        if (n == 0) return;
        toBinary(n / 2);
        System.out.print(n % 2);
    }

    // c) Binary search (the array must be sorted)
    public static int binarySearch(int[] arr, int key, int low, int high) {
        if (low > high) return -1;           // not found
        int mid = (low + high) / 2;
        if (arr[mid] == key) return mid;     // found
        if (key < arr[mid])
            return binarySearch(arr, key, low, mid - 1);
        else
            return binarySearch(arr, key, mid + 1, high);
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        int n = 5;
        System.out.println("Pattern 1:");
        pyramid(1, n);
        System.out.println("\nPattern 2:");
        rightTriangle(1, n);
        System.out.println("\nPattern 3:");
        leftTriangle(1, n);
        System.out.println("\nPattern 4:");
        shrinking(n);

        // a) Reverse
        System.out.print("\na) Enter an integer: ");
        int num = input.nextInt();
        System.out.print("Output: ");
        if (num == 0) {
            System.out.print(0);
        } else {
            reverse(num);
        }
        System.out.println();

        // b) Binary
        System.out.print("\nb) Enter an integer: ");
        int dec = input.nextInt();
        System.out.print("Binary: ");
        if (dec == 0) {
            System.out.print(0);
        } else {
            toBinary(dec);
        }
        System.out.println();

        // c) Binary search
        System.out.print("\nc) How many numbers in the array? ");
        int size = input.nextInt();
        int[] arr = new int[size];
        System.out.println("Enter the numbers in SORTED order:");
        for (int i = 0; i < size; i++) {
            arr[i] = input.nextInt();
        }
        System.out.print("Enter the number to search: ");
        int key = input.nextInt();

        int index = binarySearch(arr, key, 0, size - 1);
        if (index == -1) {
            System.out.println("Number not found");
        } else {
            System.out.println("Number found at index " + index);
        }
    }
}