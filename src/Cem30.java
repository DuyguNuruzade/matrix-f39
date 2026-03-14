import java.util.Scanner;
public class Cem30 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int cem = 0;
        int eded;

        do {
            System.out.print("Ədəd daxil et: ");
            eded = sc.nextInt();

            cem += eded;

            if (cem > 30) {
                System.out.println("Dayandır");
                break;
            }
            else if (cem == 30) {
                System.out.println("Cem OK ");
                break;
            }

        } while (cem < 30);

        if (cem < 30) {
            System.out.println("Cəm = " + cem);
        }
    }
}