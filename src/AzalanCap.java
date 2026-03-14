import java.util.Scanner;
public class AzalanCap {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Eded daxil edin: ");
        int n = sc.nextInt();

        while (n >= 1) {
            System.out.print(n +" ");
            n--;
        }
    }
}