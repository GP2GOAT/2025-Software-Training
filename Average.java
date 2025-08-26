import java.util.ArrayList;

public class Average {
    public static void main(String[] args) {
        ArrayList<Double> AverageArray = new ArrayList<>();
        // Example usage: add values and compute average
        AverageArray.add(3.1);
        AverageArray.add(7.2);
        AverageArray.add(9.5);
        AverageArray.add(4.8);
        AverageArray.add(6.3);
        // Add first 5 values
        AverageArray.add(6.7);
        AverageArray.add(8.4);
        AverageArray.add(5.9);
        // Add 3 more values
        double sum = 0;
        for (double value : AverageArray) {
            sum += value;
        }
        // Calculates sum of all values
        double totalaverage = sum / AverageArray.size();
        System.out.println("The average is: " + totalaverage);
    }
}