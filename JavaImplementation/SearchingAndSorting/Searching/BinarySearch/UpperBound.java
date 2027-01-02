package JavaImplementation.SearchingAndSorting.Searching.BinarySearch;

public class UpperBound {
    public int findTheUpperBound(int[] nums, int target)
    {
        int upperBOundOccurrence = nums.length;
        int left = 0;
        int right = nums.length -1;
        while (left <= right)
        {
            int mid = left + ((right-left)/2);

            if (nums[mid] > target)
            {
                upperBOundOccurrence = mid;
                right = mid-1;
            }
            else {
                left = mid+1;
            }
        }
        return upperBOundOccurrence;
    }

    public static void main(String[] args)
    {
        UpperBound ub = new UpperBound();

        int result = ub.findTheUpperBound(new int[]{1,2,2,3}, 2);
        System.out.println("The result is: " + result);
    }
}
