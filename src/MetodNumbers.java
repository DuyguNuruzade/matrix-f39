public class MetodNumbers {
    public static void printEvenNumbers (int n) {
        for (int i = 2; i <= n; i += 2)
        System.out.print(i + " ");
    }
    public static void main (String[] args) {
        printEvenNumbers(20);
    }
}