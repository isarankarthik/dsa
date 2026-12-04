package JavaImplementation.recursion;

public class SumOfElementsInArray {
    public static int findArraySum(int[] nums, int loc)
    {
        if (loc == nums.length)
            return 0;
        return nums[loc] + findArraySum(nums, loc + 1);
    }

    public static void main(String[] args)
    {
        int[] nums = new int[] { 1, 1, 0, 1, 1, 1 };
        
        int arraySum = findArraySum(nums, 0);
        System.out.println("The sum of the elements in the array is:" + arraySum);
    }
}
