package controlflow;
/**
 * Pseudocode
 * BEGIN
 *   INTEGER a, b, q
 *
 *   SET a = 2
 *   SET b = 50
 *
 *   WHILE (b > 0)
 *
 *         q = (b MOD 2) + a
 *
 *         IF (q MOD 3 == 0) THEN
 *               PRINT q
 *         ELSE
 *               PRINT b - 1
 *         END IF
 *
 *         b = b / 5
 *         a = a + 1
 *
 *   END WHILE
 * END
 */
public class WhileLoopMod {
    public static void main(String[] args) {
        int a = 2;
        int b = 50;
        int q;
        while (b > 0) {
            q = (b % 2) + a;
            if (q % 3 == 0) {
                System.out.println(q);
            } else {
                System.out.println(b - 1);
            }
            b = b / 5;
            a = a + 1;
        }
    }
}
