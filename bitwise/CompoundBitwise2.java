package bitwise;

/**
 *  Pseudocode (Bitwise)
 * BEGIN
 *   INTEGER x, y, z, q
 *
 *   SET x = 9
 *   SET y = 2
 *   SET z = 6
 *
 *   q = x AND y OR z
 *
 *   PRINT q
 * END
 */
public class CompoundBitwise2 {
    public static void main(String[] args) {
        int x = 9;
        int y = 2;
        int z = 6;
        int q;
        q = x & y | z;
        System.out.println("Result (q): " + q);
    }
}
