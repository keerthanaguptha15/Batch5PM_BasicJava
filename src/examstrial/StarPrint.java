package examstrial;

public class StarPrint {
    public static void main(String[] args) {
       
        int height = 8;

      
        // Printing inverted right-angled triangle
        for (int i = height; i >= 1; i--) { // outer loop for rows
            for (int j = 1; j <= i; j++) { // inner loop for stars
                System.out.print("*");
            }
            System.out.println(); // move to next line
        }

     
    }
}