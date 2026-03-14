import java.util.Scanner;
public class IkiOlculuArrayCem {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[][] numbers = new int[2][2];
        numbers[0][0] = 6;
        numbers[0][1] = -5;
        numbers[1][0] = 54;
        numbers[1][1] = 0;

        int cem = 0;
        for (int i = 0; i < numbers.length; i++) {
            for (int j = 0; j < numbers[0].length; j++) {
                cem = cem + numbers[i][j];
            }
        }
            System.out.println("Cem = " + cem);
        }
    }



