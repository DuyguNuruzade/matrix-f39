import java.util.Scanner;
public class CeminHasileNisbeti {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Ədəd daxil edin: ");
        int a = sc.nextInt();
        int cem = 0;
        int hasil = 1;

        while (a != 0) {
            int x = a % 10;
            cem += x;
            hasil *= x;
            a = a / 10;
        }
        double nisbet = (double) cem / hasil;

        System.out.println("Nisbət = " + nisbet);
    }
}