package bitwise;


public class BitwiseLogic {
    public static void main(String[] args) {

        int y1_1 = 7;
        int y1_2 = 30;
        System.out.println("Y = "+ y1_1 + ", Y = " + y1_2);
        System.out.println(y1_1 + " AND " + y1_2 + "= " + (y1_1& y1_2));
        System.out.println(y1_1 + " OR"+ y1_2 + " = " + (y1_1 |y1_2));
        System.out.println(y1_1 + " XOR " + y1_2 + "= " + (y1_1 ^ y1_2));
        

        int y2_1 = 25;
        int y2_2 = 19;
        System.out.println("Y =" +y2_1 + ", Y =" + y2_2);
        System.out.println(y2_1 + " AND "+ y2_2 + " =" + (y2_1 & y2_2));
        System.out.println(y2_1 + "OR " + y2_2 + " = " + (y2_1| y2_2));
        System.out.println(y2_1 + " XOR "+ y2_2 + "= " + (y2_1 ^ y2_2));
    }
}
