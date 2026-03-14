import java.util.Scanner;
public class Calculator {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("1.Topla ");
        System.out.println("2.Çıx ");
        System.out.println("3.Vur ");
        System.out.println("4.Böl ");
        System.out.println("Seçımınizi daxil edin: ");

            int secim = sc.nextInt();

            switch (secim) {
                case 1:
                    System.out.println("Toplananı daxil et: ");
                    int a = sc.nextInt();
                    System.out.println("Toplananı daxil et: ");
                    int b = sc.nextInt();
                    System.out.println("Cem = " + (a + b));
                    break;

                case 2:
                    System.out.println("Azalanı daxil et: ");
                    int x = sc.nextInt();
                    System.out.println("Çıxılanı daxil et: ");
                    int y = sc.nextInt();
                    System.out.println("Fərq = " + (x - y));
                    break;

                case 3:
                    System.out.println("Vuruğu daxil et: ");
                    int k = sc.nextInt();
                    System.out.println("Vuruğu daxil et: ");
                    int q = sc.nextInt();
                    System.out.println("Hasil = " + (k * q));
                    break;

                case 4:
                    System.out.println("Bölünəni daxil et: ");
                    int c = sc.nextInt();
                    System.out.println("Böləni daxil et: ");
                    int d = sc.nextInt();
                    double r = (double) c / d;
                    System.out.println("Qismət = " + r);
                    break;

                case 5:
                    System.out.println("Proqram bitdi");
                    break;

                default:
                    System.out.println("Yanlış seçim");
            }

        }
    }

