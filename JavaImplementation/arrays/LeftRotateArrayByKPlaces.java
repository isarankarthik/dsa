package JavaImplementation.arrays;

import java.util.Arrays;

public class LeftRotateArrayByKPlaces {
    public int[] leftRotateArray(int[] nums, int k)
    {
        if (k == nums.length) return nums;
        
        if (k > nums.length) 
        {
            k = k%nums.length;
        }

        // first finding the elements which are to be shifted.

        int[] shiftingElements = new int[k];

        for (int i =0; i<k; i++)
        {
            shiftingElements[i] = nums[i];
        }

        int i = 0;
        int j = k;
        while (j < nums.length)
        {
            nums[i] = nums[j];
            i++;
            j++;
        }

        j = 0;

        while (i<nums.length)
        {
            nums[i] = shiftingElements[j];
            i++;
            j++;
        }
        return nums;
    }

    public static void main(String[] args) {
        LeftRotateArrayByKPlaces left = new LeftRotateArrayByKPlaces();

        int[] rotatedArray = left.leftRotateArray(new int[]{1,2,3,4,5}, 1);
        System.out.println(Arrays.toString(rotatedArray));
    }
}
