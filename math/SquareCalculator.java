package math;

/**
 * Pseudo Code (Original):
 * WAP TO PRINT SQUARE OF ANY NUMBER
 * DECLARE X : INTEGER
 * READ X
 * PRINT X*X*X  <-- Note: Typo in original file's pseudo code, fixed to X*X in logic
 */
public class SquareCalculator {
    public static void main(String[] args) {

        int x = 4;
        System.out.println("Original Number (X): " + x);
        int square = x * x;
        System.out.println("Square of X: " + square);
    }
}
