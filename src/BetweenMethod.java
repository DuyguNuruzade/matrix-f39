import java.util.Scanner;

public class BetweenMethod {
    public static void printBetween (int start, int end ) {
        for ( int i = start; i <= end; i++)
            System.out.print(i + " ");
    }
    public static void main (String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("İlk qiymeti daxil edin: ");
        int start = sc.nextInt();
        System.out.println("Son qiymeti daxil edin: ");
        int end = sc.nextInt();

        printBetween(start, end);
    }
}