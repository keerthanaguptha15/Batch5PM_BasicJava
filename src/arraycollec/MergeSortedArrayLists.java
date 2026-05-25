package arraycollec;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public class MergeSortedArrayLists {
    public static void main(String[] args) {
       
        List<Integer> list1 = new ArrayList<>(Arrays.asList(5, 1, 9, 3));
        List<Integer> list2 = new ArrayList<>(Arrays.asList(8, 2, 7, 4, 6));

        // Merge the two lists
        List<Integer> mergedList = new ArrayList<>(list1);
        mergedList.addAll(list2);

        // Sort the merged list
        Collections.sort(mergedList);

        // Display the sorted merged list
        System.out.println("Merged and Sorted List: " + mergedList);
    }
}