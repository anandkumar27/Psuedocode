package controlflow;
/**
 * Pseudocode
 * BEGIN
 *   INTEGER p, q, r
 *
 *   SET p = 6
 *   SET q = 9
 *   SET r = 5
 *
 *   q = 1 + r
 *   q = p + r
 *
 *   IF (5 < r OR (p + q) > (r - p)) THEN
 *         p = (9 + 7) * p
 *         q = 5 + q
 *   END IF
 *
 *   PRINT p + q + r
 * END
 */
public class Conditional1 {
    public static void main(String[] args) {
        int p = 6;
        int q =9;
        int r = 5;
        q = 1 +r;
        q = p +r;
        if (5 <r || (p + q) >(r - p)) {
            p = (9 +7) * p;
            q = 5 + q;
        }

        System.out.println("Result (p + q + r): " + (p + q + r));
    }
}
