import java.util.Scanner;
public class Palindrom {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Ədədi daxil edin: ");
        int n = sc.nextInt();
        int ilk = n;
        int son = 0;

        while (n != 0) {
            int reqem = n % 10;
            son = son * 10 + reqem;
            n = n / 10;
        }

        if (ilk == son)
            System.out.println("Palindromdur");
        else
            System.out.println("Palindrom deyil!");
    }
}