package JavaImplementation.SearchingAndSorting.Searching.BinarySearch;

public class BinarySearch {
    public static int findElementUsingBinarySearch(int[] nums, int target)
    {
        int left = 0;
        int right = nums.length - 1;
        while (left <= right) {
            int mid = left + (right - left) / 2;
            if (nums[mid] == target)
                return mid;
            else if (nums[mid] > target)
                right = mid - 1;
            else
                left = mid + 1;
        }
        return -1;
    }
    
    public static void main(String[] args)
    {
        int[] nums = new int[] { -1, 0, 3, 4, 5, 6, 9, 10 };
        int target = 5;
        int result = findElementUsingBinarySearch(nums, target);
        if (result != -1)
        {
            System.out.println("Element is present at the location: " + result);
        }
        
        else {
            System.out.println("Element is not present in the array");
        }

    }
}
