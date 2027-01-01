package JavaImplementation.arrays;

import java.util.Arrays;

public class LeftRotateArrayByOne {
    public static void main(String[] args)
    {
        int[] arr = new int[]{1,2,3,4,5};
        int elementToBeRotated = arr[0];
        for (int i = 1; i<arr.length; i++)
        {
            arr[i-1] = arr[i];
        }
        arr[arr.length-1] = elementToBeRotated;

        System.out.println(Arrays.toString(arr));
    }
}
