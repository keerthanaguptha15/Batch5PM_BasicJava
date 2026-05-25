package arraycollec;

public class LongString {
    public static String findLongestString(String[] arr) {
        if (arr == null || arr.length == 0) {
            return null; // Return null if array is empty or null
        }

        String longest = arr[0]; 

        for (String str : arr) {
            if (str != null && str.length() > longest.length()) {
                longest = str;
            }
        }
        return longest;
    }

    public static void main(String[] args) {
        
        String[] words = {"apple", "banana", "watermelon", "kiwi", "strawberry"};

        String longest = findLongestString(words);

        if (longest != null) {
            System.out.println("The longest string is: " + longest);
            System.out.println("Length: " + longest.length());
        } else {
            System.out.println("Array is empty or null.");
        }
    }


}
