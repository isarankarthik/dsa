package JavaImplementation.SearchingAndSorting.Searching;

public class LinearSearch {
    public static int performLinearSearch(int[] nums, int target)
    {
        for (int i = 0; i < nums.length; i++) {
            if (nums[i] == target) {
                return i;
            }
        }
        return -1;
    }
    
    public static void main(String[] args)
    {
        int[] nums = new int[] { 2, 3, 4, 1, 5, 6, 9, 8, 7 };
        int target = 5;

        int result = performLinearSearch(nums, target);
        if (result != -1) {
            System.out.println("The element " + target + "is at the " + result + "location in the array");
        } else {
            System.out.println("The element is not present in the array");
        }
    }
}
