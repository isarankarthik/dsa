package JavaImplementation.arrays;

public class MissingNumber {
    public static void main(String[] args)
    {
        int[] nums = new int[] { 3, 0, 1 };
        int inputArrayLength = nums.length;
        
        int originalSum = 0;
        int arraySum = 0;
        for (int num : nums)
        {
            arraySum += num;
        }

        originalSum = ((inputArrayLength) * (inputArrayLength + 1)) / 2;
        System.out.println("The missing number is:"+ (originalSum - arraySum));
    }
}
