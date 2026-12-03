package JavaImplementation.arrays;
import java.util.Arrays;

public class MoveZerosToTheEnd {
    public static void main(String[] args)
    {
        int[] nums = new int[] { 0, 0, 0, 3, 12, 1, 3, 4, 5, 0, 12, 4, 5 };

        int j = 0;
        int i = 0;
        while (i<nums.length)
        {
            if (nums[i] != 0) {
                int temp = nums[i];
                nums[i] = nums[j];
                nums[j] = temp;
                j++;
            }
            i++;
        }
        System.out.println(Arrays.toString(nums));
    }
}
