import java.util.Scanner;

public class IsEvenMethod {
    public static void printIsEven (int n) {
        if ( n % 2 == 0)
            System.out.println("True");
        else
            System.out.println("False");
    }
    public static void main (String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Ədədi daxil edin: ");
        int n = sc.nextInt();

        printIsEven(n);
    }
}