public class Conditional {
    public static void quadratic(int a, int b, int c) {
        //Check if it is a quadratic equation
        if (a == 0) {
            System.out.println("Not a quadratic equation");
            return;
        }
    //Calculate # of roots
       int discriminant = b * b - 4 * a * c;
       int root;
       if (discriminant == 0) {
        root = 1;
        } else if (discriminant > 0) {
            root = 2;
        } else {
            root = 0;
        }
        System.out.println("Root(s) = " + root);
    //Parabola direction
        if (a > 0) {
            System.out.println("Parabola opens upwards");
        } else if (a < 0) {
            System.out.println("Parabola opens downwards");
        } else {
            System.out.println("Not a parabola");
        }
    }
    public static void main(String[] args) {
        quadratic(1, 9, 4);
    }

}

