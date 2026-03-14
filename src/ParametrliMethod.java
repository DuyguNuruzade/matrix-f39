import java.util.Scanner;

public class ParametrliMethod {
    public static void printSquare (int n) {
            System.out.print("Ədədin kvadratı= " + (n * n));
    }
    public static void main (String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();

        printSquare(n);
    }
}