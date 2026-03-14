import java.util.Scanner;
public class SifirOlduqdaStop {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int eded;
        int cem = 0;

        do {
            System.out.print("Ədəd daxil et: ");
             eded = sc.nextInt();

            cem = cem + eded;

        } while (eded != 0);

        System.out.println("Cəm = " + cem);
    }
}