import java.util.Scanner;
public class Menyu {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Menyu");
        System.out.println("1.Valyuta çevirici");
        System.out.println("2.Bədən kütlə indeksi (BMI)");
        System.out.println("3.Vergi hesablayıcı");
        System.out.println("4.Qiymət/Grade kalkulyatoru");
        System.out.println("5.Taksi haqqı hesablayıcı");
        System.out.println("6.Üçbucaq növü təyini");
        System.out.println("7.Seçiminizi daxil edin");

        int secim = sc.nextInt();

        switch (secim ) {
            case 1:
                System.out.println("Məbləği daxil edin: ");
                double mebleg = sc.nextDouble();

                System.out.print("Hansı valyutadan : ");
                String from = sc.next().toUpperCase();

                System.out.print("Hansı valyutaya : ");
                String to = sc.next().toUpperCase();
                double qiymet = 0;
                boolean netice = true;
                if (from.equals("AZN") && to.equals("USD"))
                    qiymet = mebleg * 0.59;
                else if (from.equals("AZN") && to.equals("EUR"))
                    qiymet = mebleg * 0.54;
                else if (from.equals("USD") && to.equals("AZN"))
                    qiymet = mebleg * 1.70;
                else if (from.equals("EUR") && to.equals("AZN"))
                    qiymet = mebleg * 1.85;
                else if (from.equals(to))
                    qiymet = mebleg;
                else
                    netice = false;
                if (netice)
                    System.out.println("Nəticə: " + qiymet + " " + to);
                else
                    System.out.println("Xəta! Yalnız AZN, USD, EUR dəstəklənir.");

        }

        switch (secim) {
            case 2:


                System.out.print("Çəki: ");
                double weight = sc.nextDouble();

                System.out.print("Boy: ");
                int height = sc.nextInt();

                double heightM = (double) height / 100;

                double bmi = weight / (heightM * heightM);

                System.out.println("BMI: " + bmi);

                if (bmi < 18.5)
                    System.out.println("Zəif");
                else if (bmi < 25)
                    System.out.println("Normal");
                else if (bmi < 30)
                    System.out.println("Artıq çəki");
                else
                    System.out.println("Piylənmə");
                break;

            case 3:

                System.out.print("Aylıq maaş: ");
                double salary = sc.nextDouble();

                System.out.print("Resident? (true/false): ");
                boolean resident = sc.nextBoolean();

                double tax = 0;

                if (resident) {
                    if (salary <= 500)
                        tax = 0;
                    else if (salary <= 2000)
                        tax = (salary - 500) * 0.10;
                    else
                        tax = (1500 * 0.10) + (salary - 2000) * 0.15;
                } else {
                    tax = salary * 0.20;
                }

                double netSalary = salary - tax;

                System.out.println("Vergi: " + tax);
                System.out.println("Net maaş: " + netSalary);
                break;


        }

    }
}
