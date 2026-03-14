import java.util.Scanner;

public class SumMethod {
    public static void printSum (int a, int b) {
        System.out.print("Cəm = " + (a + b));
    }
    public static void main (String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Birinci ədəd: ");
        int a = sc.nextInt();
        System.out.println("İkinci ədəd: ");
        int b = sc.nextInt();

        printSum( a, b);
    }
}