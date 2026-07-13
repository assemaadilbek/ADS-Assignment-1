import java.util.Scanner;

public class Task2 {

    /*
     * Reads the array one element at a time using recursion.
     *
     * When index becomes equal to the array length, the whole array
     * has already been filled, so the method stops.
     *
     * Time complexity: O(size), because every element is read once.
     * Space complexity: O(size), because each recursive call stays
     * in the call stack until the input is complete.
     */
    public static void readArray(Scanner scanner, int[] array, int index) {
        if (index == array.length) {
            return;
        }

        array[index] = scanner.nextInt();
        readArray(scanner, array, index + 1);
    }

    /*
     * Finds the sum of the first n elements of the array.
     *
     * If n is 0, there are no elements to add, so the result is 0.
     *
     * Otherwise, the method first finds the sum of the first n - 1
     * elements and then adds the next element, array[n - 1].
     *
     * For example, for n = 3:
     * sumFirstN(array, 3)
     * = sumFirstN(array, 2) + array[2]
     *
     * This is correct because the first n elements are exactly
     * the first n - 1 elements plus the element at position n - 1.
     *
     * Time complexity: O(n), because one element is processed
     * during each recursive call.
     *
     * Space complexity: O(n), because the recursion creates
     * n call-stack frames.
     */
    public static long sumFirstN(int[] array, int n) {
        if (n == 0) {
            return 0;
        }

        return sumFirstN(array, n - 1) + array[n - 1];
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int size = scanner.nextInt();
        int[] array = new int[size];

        readArray(scanner, array, 0);

        int n = scanner.nextInt();

        System.out.println(sumFirstN(array, n));

        scanner.close();
    }
}
