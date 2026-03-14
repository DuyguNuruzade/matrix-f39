public class Array {
    public static void main(String[] args) {
        int[] array = new int[5];
        array [0] = 4;
        array [1] = 7;
        array [2] = 9;
        array [3] = 2;
        array [4] = 1;
        array[0] = array[array.length - 1];
        for (int i = 0; i < array.length - 1; i++) {
            array[i] = array[i + 1];

        }
        for (int i = 0; i < array.length; i++) {
            System.out.print(array[i] + " ");

                }
            }

        }






