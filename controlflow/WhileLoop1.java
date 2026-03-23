package controlflow;

/**
 * Pseudocode (While Loop)
 * BEGIN
 *   INTEGER a, b, c, d, e
 *
 *   SET a = 50
 *   SET b = 25
 *   SET c = 3
 *   SET e = 0
 *
 *   WHILE (c > 0)
 *         d = a MOD b
 *         e = e + d + a
 *         c = c - 1
 *   END WHILE
 *
 *   PRINT e
 * END
 */
public class WhileLoop1 {
    public static void main(String[] args) {
        int a = 50;
        int b = 25;
        int c = 3;
        int d;
        int e = 0;
        while (c > 0) {
            d = a % b;
            e = e + d + a;
            c = c - 1;
        }
        System.out.println("Result (e): " + e);
    }
}
