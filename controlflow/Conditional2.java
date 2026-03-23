package controlflow;
/**
 * Pseudocode
 * BEGIN
 *   INTEGER x, y, z
 *
 *   SET x = 10
 *   SET y = 16
 *   SET z = 5
 *
 *   IF (x > y) THEN
 *         x = x * y
 *   ELSE
 *         y = x / z
 *   END IF
 *
 *   IF (z > y) THEN
 *         z = z + y
 *   ELSE
 *         y = z / 2
 *   END IF
 *
 *   PRINT (x + y + z)
 * END
 */
public class Conditional2 {
    public static void main(String[] args) {
        int x =10;
        int y =16;
        int z =5;
        if (x > y) {
            x = x * y;
        } else {
            y = x /z;
        }
        if (z >y) {
            z = z +y;
        } else {
            y = z/ 2;
        }
        System.out.println("Result (x + y + z): " + (x + y + z));
    }
}
