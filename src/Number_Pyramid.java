import java.util.Scanner;

public class Number_Pyramid {

    public static void numberPyramid(int n) {
        for(int i = 1; i <= n; i++) {
            for(int j = 1; j <= n - i; j++) {
                System.out.print(" ");
            }
            for(int j = 1; j <= i; j++) {
                System.out.print(i + " ");
            }
            System.out.println();
        }
    }
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter input: ");
        int n = input.nextInt();

        numberPyramid(n);
    }
}
