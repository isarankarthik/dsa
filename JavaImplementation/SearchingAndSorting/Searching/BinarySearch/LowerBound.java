package JavaImplementation.SearchingAndSorting.Searching.BinarySearch;

public class LowerBound {
    public int findTheLowerBound(int[] nums, int target)
    {
        int lowerBound = nums.length;
        int left = 0;
        int right = nums.length-1;
        while (left <= right)
        {
            int mid = left + ((right-left)/2);
            if (nums[mid] >= target)
            {
                lowerBound = mid;
                right = mid-1;
            }
            else {
                left = mid+1;
            }
        }
        return lowerBound;
    }

    public static void main(String[] args) {
        LowerBound low = new LowerBound();

        int lower = low.findTheLowerBound(new int[]{1,2,2,3,}, 2);
        System.out.println("The lower bound of the element is :" + lower);
    }
}
