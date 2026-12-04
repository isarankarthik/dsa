package JavaImplementation.arrays;

public class SingleNumber {
    public static void main(String[] args)
    {
        int[] nums = new int[] { 2, 2, 2, 2, 3, 3, 1 };
        int singleNumberPresent = 0;
        for (int num : nums)
        {
            singleNumberPresent = singleNumberPresent ^ num;
        }
        System.out.println("The only single number is :" + singleNumberPresent);
    }
}
