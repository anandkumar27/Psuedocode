package controlflow;

/**
 * Pseudocode
 * BEGIN
 *   SET x = 0
 *   SET n = 1
 *
 *   WHILE (n <= 100)
 *         x = x + n
 *         n = n + 1
 *   END WHILE
 *
 *   WRITE x
 * END
 */
public class WhileLoopSum {
    public static void main(String[] args) {
        int x = 0;
        int n = 1;
        while (n <= 100) {
            x = x + n;
            n = n + 1;
        }
        System.out.println("Result (x): " + x);
    }
}
