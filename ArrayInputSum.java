import java.util.Scanner;

public class ArrayInputSum {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int[] arr = new int[10];
        int sum = 0;
        int count = 0;

        System.out.println("Enter numbers (0 or negative to stop):");

        // Input until stop
        for (int i = 0; i < arr.length; i++) {
            int num = sc.nextInt();

            if (num <= 0) {
                break;
            }

            arr[count] = num;
            sum += num;
            count++;
        }

        // Display numbers
        System.out.println("Numbers entered:");
        for (int i = 0; i < count; i++) {
            System.out.print(arr[i] + " ");
        }

        // Sum
        System.out.println("\nSum = " + sum);
    }
}