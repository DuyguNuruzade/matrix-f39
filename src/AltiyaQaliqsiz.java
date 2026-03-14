import java.util.Scanner;
public class AltiyaQaliqsiz {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Arrayin ölçüsünü daxil edin: ");
        int n = sc.nextInt();
        int[] array = new int[n];

        for (int i = 0; i < n; i++) {
            System.out.print("Element " + i + ": ");
            array[i] = sc.nextInt();
        }

        int cem = 0;
        int say = 0;

        for (int i = 0; i < n; i++) {
            if (array[i] > 0 && array[i] % 6 == 0) {
                cem += array[i];
                say++;
            }
        }

        System.out.println("6-ya bölünən müsbət ədədlərin cəmi: " + cem);
        System.out.println("6-ya bölünən müsbət ədədlərin sayı: " + say);
    }
}