package math;

/**
 * Pseudo Code:
 * WAP TO FIND AREA AND CIRCUMFERENCE OF CIRCLE.
 * DECLARE RADIUS : INTEGER
 * READ RADIUS
 * DECLARE PI : CONSTANT
 * DECLARE AREA : REAL
 * DECLARE CIRCUMFERENCE : REAL
 * AREA = PI * RADIUS * RADIUS
 * CIRCUMFERENCE = 2 * PI * RADIUS
 * PRINT AREA
 * PRINT CIRCUMFERENCE
 */
public class AreaOfCircle {
    public static void main(String[] args) {
        int radius = 5;
        final double PI = Math.PI;
        double area = PI * radius * radius;
        double circumference = 2 * PI * radius;
        System.out.println("Radius: " + radius);
        System.out.println("Area of Circle: " + area);
        System.out.println("Circumference of Circle: " + circumference);
    }
}
