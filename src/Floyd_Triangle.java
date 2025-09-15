import java.util.Scanner;

public class Floyd_Triangle {
    public static void floydsTriangle(int n) {
        int counter = 1;
        for(int i = 1; i <= n; i++) {
            for(int j = 1; j <= i; j++) {
                System.out.print(counter + " ");
                counter++;
            }
            System.out.println();
        }
    }
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter an input: ");
        int n = input.nextInt();

        floydsTriangle(n);
    }
}
