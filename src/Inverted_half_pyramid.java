import java.util.Scanner;

public class Inverted_half_pyramid {

    public static void invertedHalfPyramid (int n) {
        for(int i = 1; i <= n; i++) {
            for(int j = 1; j <= (n - i + 1); j++) {
                System.out.print(j + " ");
            }
            System.out.println();
        }
    }
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter the no. of columns and rows: ");
        int n = input.nextInt();

        invertedHalfPyramid(n);

    }
}
