package controlflow;
/**
 * Pseudocode
 * BEGIN
 *   INTEGER a, b, c
 *
 *   SET a = 7
 *   SET b = 10
 *   SET c = 9
 *
 *   FOR a FROM 9 TO 4
 *
 *         IF ((b AND c) < (c + b)) THEN
 *               CONTINUE
 *         ELSE
 *               BREAK
 *         END IF
 *
 *         a = (5 + 6) * c
 *
 *   END FOR
 *
 *   PRINT a + b
 * END
 */
public class ForLoopContinueBreak {
    public static void main(String[] args) {
        int a = 7;
        int b = 10;
        int c = 9;
        for (a = 9; a >= 4; a--) {
            if ((b & c) < (c + b)) {
                continue;
            } else {
                break;
            }
        }

        System.out.println("Result (a + b): " + (a + b));
    }
}
