package JavaImplementation.arrays;

import java.util.Arrays;

public class RearrangeElementsBySign {
    public int[] reArrangeElements(int[] nums)
    {
        int[] result = new int[nums.length];
        int positiveIndex = 0;
        int negativeIndex = 1;
        for (int num : nums)
        {
            if (num > 0)
            {
                result[positiveIndex] = num;
                positiveIndex+=2;
            }
            else {
                result[negativeIndex] = num;
                negativeIndex+=2;
            }
        }
        return result;
    }

    public static void main(String[] args)
    {
        RearrangeElementsBySign rearr = new RearrangeElementsBySign();

        int[] changedArray = rearr.reArrangeElements(new int[]{ 2, 4, 5, -1, -3, -4});
        System.out.println(Arrays.toString(changedArray));
    }
}
