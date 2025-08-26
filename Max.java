import java.util.ArrayList;

public class Max {
    public static void main(String[] args) {
        int largest = Max();
        System.out.println("The largest number is: " + largest);
    }

    public static int Max() {
        int[] MaxArray = {3, 7, 9};
        int largest = MaxArray[0];
        for (int i = 1; i < MaxArray.length; i++) {
            if (MaxArray[i] > largest) {
                largest = MaxArray[i];
            }
        }
        return largest;
    }
}
    