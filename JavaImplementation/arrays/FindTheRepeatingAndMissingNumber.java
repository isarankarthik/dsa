package JavaImplementation.arrays;

import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;

public class FindTheRepeatingAndMissingNumber {
    public int[] findMissingAndRepeatNumber(int[] nums)
    {
        int[] result = new int[2];
        int givenSum = 0;
        int arrayLength = nums.length;
        Set<Integer> uniqueSet = new HashSet<Integer>();

        for (int num : nums)
        {
            if (!uniqueSet.contains(num))
            {
                givenSum+=num;
                uniqueSet.add(num);
            }
            else {
                result[0] = num;
            }
        }

        int nNumberSum = ((arrayLength) * (arrayLength+1))/2;
        result[1] = nNumberSum - givenSum;
        return result;
    }

    public static void main(String[] args)
    {
        FindTheRepeatingAndMissingNumber missingNumber = new FindTheRepeatingAndMissingNumber();

        int[] result = missingNumber.findMissingAndRepeatNumber(new int[]{3, 5, 4, 1, 1});
        System.out.println(Arrays.toString(result));
    }
}
