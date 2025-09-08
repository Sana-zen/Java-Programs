import java.util.Scanner;

public class Hollow_Rectangle {

    public static void hollowRectangle(int totalRows, int totalCols) {
        for(int i = 1; i <= totalRows; i++) {
            for(int j = 1; j <= totalCols; j++) {
                if(i == 1 || i == totalRows || j == 1 || j == totalCols) {
                    System.out.print("* ");
                } else {
                    System.out.print("  ");
                }
            }
            System.out.println();
        }
    }
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.println("Enter total no. of rows: ");
        int totalRows = input.nextInt();

        System.out.println("Enter total no. of Columns: ");
        int totalCols = input.nextInt();

        hollowRectangle(totalRows, totalCols);
    }
}
