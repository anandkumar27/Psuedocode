package arithmetic;
public class ArithmeticOperations {
    public static void main(String[] args) {

        /*
        a<- 5,
        b <- 10,
        a<- a * 2,
        b <- a +3,
        a <- b - 4,
        b <-a * 2,
        PRINT a, b
        */
        int a1 = 5;
        int b1 =10;
        a1 =a1 * 2;
        b1 =a1 + 3;
        a1 = b1 -4;
        b1 =a1 * 2;
        System.out.println("a = " + a1 + ", b = " + b1);


        /*
        a <- 5,
        b <-10,
        a <- a + 5,
        b <-a + 2,
        a <- a- 1,
        a <- a *3,
        b <- a +b,
        PRINT a, b
        */
        int a2 = 5;
        int b2 = 10;
        a2 = a2 + 5;
        b2 = a2 +2;
        a2 = a2 - 1;
        a2 =a2 * 3;
        b2 = a2 + b2;
        System.out.println("a = " + a2 + ", b = " + b2);


        /*
        x <-4,
        y <- 6,
        x <- x + y,
        y <- x -2,
        x <-y * 3,
        y <- x +y,
        PRINT x, y
        */
        int x3 = 4;
        int y3 = 6;
        x3 = x3 + y3;
        y3 = x3 -2;
        x3 =y3 * 3;
        y3 = x3 +y3;
        System.out.println("x = " +x3 + ", y =" + y3);


        /*
        p<-8,
        q <- 3,
        r <-2,
        p <- p + q,
        q <- p * r,
        p <-q -4,
        r <- p +q,
        PRINT p, q, r
        */
        int p4 = 8;
        int q4 = 3;
        int r4 = 2;
        p4 = p4 +q4;
        q4 =p4 * r4;
        p4 = q4 -4;
        r4 = p4 + q4;
        System.out.println("p = " + p4 + ", q = " + q4 + ", r = " + r4);


        /*
        a <- 2,
        b <- 4,
        a <- a + b,
        b <- a + b,
        a <- b - a,
        b <- a * b,
        PRINT a, b
        */
        int a5 = 2;
        int b5 = 4;
        a5 = a5 + b5;
        b5 = a5 + b5;
        a5 = b5 - a5;
        b5 = a5 * b5;
        System.out.println("a = " + a5 + ", b = " + b5);

        /*
        n <- 10, n <- n + 1, n <- n * 2, n <- n - 3, n <- n / 3, PRINT n
        */
        int n6 = 10;
        n6 = n6 + 1;
        n6 = n6 * 2;
        n6 = n6 - 3;
        n6 = n6 / 3;
        System.out.println("n = " + n6);


        /*
        a <- 1,
        b <- 2,
        c <-3,
        a <- b + c,
        b <- a *2,
        c <-b - a,
        a <- c +b,
        PRINT a, b, c
        */
        int a7 = 1;
        int b7 = 2;
        int c7 = 3;
        a7 = b7 +c7;
        b7 =a7 * 2;
        c7 = b7 -a7;
        a7 = c7 + b7;
        System.out.println("a = " + a7 + ", b = " + b7 + ", c = " + c7);
    }
}
