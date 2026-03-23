package arithmetic;
public class IncrementOperations {
    public static void main(String[] args) {
        /*
        DECLARE X : INTEGER
        SET X: 5
        INCREMENT X
        PRINT X
        */
        int x1 = 5;
        x1++;
        System.out.println("X = " + x1);


        /*
        x <- 3,
        y <- 5,
        INCREMENT x,
        y <- x + y,
        INCREMENT y,
        x <- y * 2,
        PRINT x, y
        */
        int x2 = 3;
        int y2 = 5;
        x2++;
        y2 = x2 + y2;
        y2++;
        x2 = y2 * 2;
        System.out.println("x = " + x2 + ", y = " + y2);
    }
}
