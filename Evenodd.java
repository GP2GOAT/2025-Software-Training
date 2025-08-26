public class Evenodd {
    public static boolean EvenOdd(int input) {
        if (input % 2 == 0) {
            return true; // Even
        } else {
            return false; // Odd
        }
    }

    public static void main(String[] args) {
        System.out.println(EvenOdd(4));
    }
}
