import java.util.Scanner;

public class Program2 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter the value of n: ");
        int n = scanner.nextInt();
        if (n <= 0) {
            System.out.println("Please enter a positive integer.");
        } else {
            for (int i = 1; i <= n; i++) {
                int oddNumber = 2 * i - 1;  
                System.out.print(oddNumber);
                if (i < n) {
                    System.out.print(", ");
                }
            }
            System.out.println();  
        }

        scanner.close();
    }
}