package arraycollec;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class MinMaxArrayList {
    public static void main(String[] args) {
        // Create and initialize the ArrayList with sample integers
        List<Integer> numbers = new ArrayList<>();
        numbers.add(5);   numbers.add(3);   numbers.add(7);   numbers.add(9);

        if (numbers.isEmpty()) {
            System.out.println("The list is empty. Cannot find min or max.");
            return;
        }

     
           int minManual = numbers.get(0);
        int maxManual = numbers.get(0);

        for (int num : numbers) {
            if (num < minManual) {
                minManual = num;
            }
            if (num > maxManual) {
                maxManual = num;
            }
        }

        System.out.println("\nUsing manual iteration:");
        System.out.println("Minimum value: " + minManual);
        System.out.println("Maximum value: " + maxManual);
    }
}

