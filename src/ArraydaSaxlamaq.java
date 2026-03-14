import java.util.Scanner;
public class ArraydaSaxlamaq {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int [] array = {3,-9, 0, 5, 21, -54, -7};
        for (int i = 0; i < array.length; i++) {
        if (array[i] >= 0) {
            array [i] = array [i] +2;
        }
        }

        for (int i = 0; i < array.length; i++) {
            System.out.print(array[i] + " ");
        }
        }
    }
