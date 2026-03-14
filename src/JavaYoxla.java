import java.util.Scanner;
public class JavaYoxla {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String soz;
        do {
            soz = sc.next();
            if ("java".equals(soz)) {
                System.out.println("OK");
        }
    }
    while (!"java".equals(soz));
    }
}
