import java.util.Scanner;

public class Palindromic_Pyramid {

    public static void palindromicPattern(int n) {
        for(int i = 1; i <= n; i++) {
            for(int j = 1; j <= n- i; j++) {
                System.out.print(" ");
            }
            for(int j = i; j >= 1; j++) {
                System.out.print(j + " ");
            }
            for(int j = i - 1; j >= 1; j--) {
                System.out.print(j + " ");
            }

            System.out.println();
        }
    }
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter input: ");
        int n = input.nextInt();

        palindromicPattern(n);
    }
}
