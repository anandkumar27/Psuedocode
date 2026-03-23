package bitwise;

public class CompoundBitwise {
    public static void main(String[] args) {
        /*
         DECLARE X = 9 , Y = 2 , Z = 6
         DECLARE A : INTEGER
         A = X AND Y XOR Z
         PRINT A
        */
        int x =9;
        int y = 2;
        int z =6;
        int a = x & y ^ z;
        System.out.println("X = " + x + ", Y = "+y + ", Z = "+ z);
        System.out.println("A = X & Y ^ " +
                "Z");
        System.out.println("A = "+ a);
    }
}
