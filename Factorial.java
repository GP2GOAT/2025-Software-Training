import java.util.ArrayList;

public class Factorial{
    public static void main(String[] args) {
    //Numbers for factorial:
    int[] input = {7, 9, 5, 4, 8};

    ArrayList<Integer> FinalAnswer = new ArrayList<Integer>(); 
        for (int i = 0; i < input.length; i++) {
            int factorial = input[i];
            //Make sure the next for loop is ran through all numbers

            for (int n = input[i] - 1; n > 0; n--) {
                factorial *= n;
                //Calculation
            }
            FinalAnswer.add(factorial);
        }
    //Output
    System.out.println("The factorials are: " + FinalAnswer);
    }
}


