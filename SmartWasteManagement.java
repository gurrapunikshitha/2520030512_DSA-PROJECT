import java.util.Arrays;
import java.util.Scanner;

class SmartWasteManagement {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // Number of bins
        System.out.print("Enter number of bins: ");
        int n = sc.nextInt();

        int[] binLevel = new int[n];

        // Input fill level of each bin
        for (int i = 0; i < n; i++) {
            System.out.print("Enter fill level of Bin " + (i + 1) + " (0-100): ");
            binLevel[i] = sc.nextInt();
        }

        // Display bin status
        System.out.println("\n--- Bin Status ---");
        for (int i = 0; i < n; i++) {
            System.out.print("Bin " + (i + 1) + ": ");
            if (binLevel[i] >= 80) {
                System.out.println("FULL");
            } else if (binLevel[i] >= 40) {
                System.out.println("HALF FILLED");
            } else {
                System.out.println("EMPTY");
            }
        }

        // Sorting bins by fill level
        Arrays.sort(binLevel);
        System.out.println("\nSorted Fill Levels (Ascending):");
        for (int level : binLevel) {
            System.out.print(level + " ");
        }

        // Searching a bin level
        System.out.print("\n\nEnter fill level to search: ");
        int key = sc.nextInt();

        int result = Arrays.binarySearch(binLevel, key);

        if (result >= 0) {
            System.out.println("Fill level found at index: " + result);
        } else {
            System.out.println("Fill level not found");
        }

        sc.close();
    }
}