package controlflow;
/**
 * Pseudocode
 * BEGIN
 *   INTEGER p, q, r
 *
 *   SET p = 0
 *   SET q = 2
 *   SET r = 9
 *
 *   r = 7 + p
 *   q = q + r
 *
 *   FOR each r FROM 1 TO 7
 *         p = (p + p) + q
 *
 *         IF ((p + q) < (8 - p) OR (8 < p)) THEN
 *               p = (p + 2) + q
 *               BREAK
 *         END IF
 *   END FOR
 *
 *   PRINT p + q
 * END
 */
public class ForLoopBreak {
    public static void main(String[] args) {
        int p = 0;
        int q = 2;
        int r = 9;
        r = 7 + p;
        q = q + r;
        for (r = 1; r <= 7; r++) {
            p = (p + p) + q;
            if ((p + q) < (8 - p) || (8 < p)) {
                p = (p + 2) + q;
                break;
            }
        }
        System.out.println("Result (p + q): " + (p + q));
    }
}
