import java.util.Scanner;

public class OddSeries {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        System.out.print("Enter a value for a: ");
        int a = sc.nextInt();  
        
        System.out.print("Output: ");
        for (int i = 1; i <= a; i++) {
            int oddNumber = 2 * i - 1; 
            System.out.print(oddNumber);
            
            if (i < a) {
                System.out.print(", ");
            }
        }
    }
}
