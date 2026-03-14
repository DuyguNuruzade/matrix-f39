import java.util.Scanner;
public class Cevrilme {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Ədədi daxil edin: ");
        int n = sc.nextInt();

        int count = 0;

        while (n != 1) {
            if (n % 2 == 0) {
                n = n / 2;
            } else {
                n += 1;
            }
            count ++;
        }

        System.out.println(count);
    }
}