import java.util.Scanner;
public class EdedinReqemleriCemi {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Ədəd daxil edin: ");
        int a = sc.nextInt();
        int sum = 0;

        while (a != 0) {
            sum = sum + a % 10;
            a = a / 10;
        }

        System.out.println("Rəqəmlərin cəmi: " + sum);
    }
}