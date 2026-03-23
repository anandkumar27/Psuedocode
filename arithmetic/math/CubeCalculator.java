package math;

/**
 * Pseudo Code:
 * WAP TO PRINT CUBE OF ANY NUMBER
 * DECLARE X : INTEGER
 * READ X
 * PRINT X*X*X
 */
public class CubeCalculator {
    public static void main(String[] args) {
        int x = 3;
        System.out.println("Original Number (X): " + x);
        int cube = x * x * x;
        System.out.println("Cube of X: " + cube);
    }
}
