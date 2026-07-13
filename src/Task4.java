import java.util.Scanner;

public class Task4 {

    /*
     * Reads N numbers and prints them in reverse order.
     *
     * The current number is read before the recursive call,
     * but it is printed only after the recursive call finishes.
     * Because of this, the last entered number is printed first.
     *
     * When count becomes 0, there are no numbers left to read,
     * so the recursion stops.
     *
     * Time complexity: O(n)
     * Every number is read once and printed once.
     *
     * Space complexity: O(n)
     * The recursion creates one call-stack frame for each number.
     *
     * No arrays, collections, or loops are used.
     */
    public static void printReverse(Scanner scanner, int count) {
        if (count == 0) {
            return;
        }

        int number = scanner.nextInt();

        printReverse(scanner, count - 1);

        if (count == 1) {
            System.out.print(number);
        } else {
            System.out.print(" " + number);
        }
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int n = scanner.nextInt();

        printReverse(scanner, n);
        System.out.println();

        scanner.close();
    }
}
