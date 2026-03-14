import java.util.Scanner;

public class FindMaxMethod {
    public static int printfindMax (int a, int b, int c ) {
        if (a > b && a > c)
            return a;
        else if (b > a && b > c)
            return b;
        else
            return c;
    }
    public static void main (String[] args) {
        Scanner sc = new Scanner(System.in);
        int a = sc.nextInt();
        int b = sc.nextInt();
        int c = sc.nextInt();

        int max = printfindMax(a, b, c);
        System.out.println("En boyuk eded = " + max);

    }
}