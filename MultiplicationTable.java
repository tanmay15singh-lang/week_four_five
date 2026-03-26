import java.util.Scanner;

public class MultiplicationTable {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int[] table = new int[10];

        System.out.print("Enter a number: ");
        int num = sc.nextInt();

        // Store values
        for (int i = 0; i < table.length; i++) {
            table[i] = num * (i + 1);
        }

        // Display
        for (int i = 0; i < table.length; i++) {
            System.out.println(num + " * " + (i + 1) + " = " + table[i]);
        }
    }
}