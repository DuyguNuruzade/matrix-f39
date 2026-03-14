public class MukemmelEded {
    public static void main(String[] args) {
        System.out.println("Mükəmməl ədədlər:");

        for (int n = 1; n <= 500; n++) {
            int sum = 0;

            for (int i = 1; i < n; i++) {
                if (n % i == 0) {
                    sum += i;
                }
            }

            if (sum == n) {
                System.out.println(n);
            }
        }

    }
}