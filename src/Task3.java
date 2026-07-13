import java.util.Scanner;

public class Task3 {

    /*
     * Finds the sum:
     *
     * b^0 + b^1 + b^2 + ... + b^n
     *
     * When n is 0, the sum contains only b^0, which is 1.
     *
     * For a larger n, the previous result is:
     *
     * 1 + b + b^2 + ... + b^(n - 1)
     *
     * Multiplying it by b gives:
     *
     * b + b^2 + ... + b^n
     *
     * Then we add 1 for b^0. Therefore:
     *
     * sumOfPowers(b, n) = 1 + b * sumOfPowers(b, n - 1)
     *
     * This is correct because every recursive call calculates the sum
     * for one smaller exponent, and the current call adds the missing
     * highest power.
     *
     * Time complexity: O(n)
     * The method makes one recursive call for every exponent from n to 0.
     * Each call performs only one multiplication and one addition.
     *
     * Space complexity: O(n)
     * The recursion creates n call-stack frames.
     */
    public static long sumOfPowers(long b, int n) {
        if (n == 0) {
            return 1;
        }

        return 1 + b * sumOfPowers(b, n - 1);
    }

    /*
     * Prints the expression:
     *
     * b^0 + b^1 + ... + b^n
     *
     * It is also recursive, so no loop is needed.
     *
     * Time complexity: O(n), because every term is printed once.
     * Space complexity: O(n), because the recursion depth is n + 1.
     */
    public static void printExpression(long b, int exponent, int n) {
        if (exponent > n) {
            return;
        }

        System.out.print(b + "^" + exponent);

        if (exponent < n) {
            System.out.print(" + ");
        }

        printExpression(b, exponent + 1, n);
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        long b = scanner.nextLong();
        int n = scanner.nextInt();

        printExpression(b, 0, n);
        System.out.println(" = " + sumOfPowers(b, n));

        scanner.close();
    }
}
