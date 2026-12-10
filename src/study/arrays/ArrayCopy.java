package study.arrays;

import java.util.Arrays;

public class ArrayCopy {
    public static void main(String[] args) {
        int[] array = new int[2];
        array[0] = 41;
        array[1] = 12;
        System.out.print(Arrays.toString(array));

        int[] array2 = new int[3];
        System.arraycopy(array, 0, array2, 0, array.length);
        array2[2] = 7;
        System.out.print(Arrays.toString(array2));
    }
}
