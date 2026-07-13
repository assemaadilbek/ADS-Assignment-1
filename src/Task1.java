import java.util.Scanner;

public class Task1 {

    /*
     * This recursive method returns:
     * 1² + 2² + ... + n²
     *
     * Base case:
     * If n = 0, there are no numbers to add, so the result is 0.
     *
     * Recursive case:
     * The sum up to n is equal to the sum up to n - 1 plus n²:
     *
     * sumOfSquares(n) = sumOfSquares(n - 1) + n²
     *
     * Why it is correct:
     * The recursive call correctly finds the sum from 1² to (n - 1)².
     * Then the method adds the last required term, n².
     * Therefore, the returned result is 1² + 2² + ... + n².
     *
     * Time complexity: O(n)
     * The method makes one recursive call for every value from n to 0.
     *
     * Auxiliary space complexity: O(n)
     * The recursion uses n call-stack frames.
     */
    public static long sumOfSquares(int n) {
        if (n == 0) {
            return 0;
        }

        return sumOfSquares(n - 1) + (long) n * n;
    }

    /*
     * This method recursively prints:
     * 1² + 2² + ... + n²
     *
     * Time complexity: O(n)
     * Each term is printed once.
     *
     * Auxiliary space complexity: O(n)
     * The recursion depth is n.
     */
    public static void printExpression(int current, int n) {
        if (current > n) {
            return;
        }

        System.out.print(current + "\u00B2");

        if (current < n) {
            System.out.print(" + ");
        }

        printExpression(current + 1, n);
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int n = scanner.nextInt();

        printExpression(1, n);
        System.out.println(" = " + sumOfSquares(n));

        scanner.close();
    }
}
