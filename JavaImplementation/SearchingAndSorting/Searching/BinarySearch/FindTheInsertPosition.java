package JavaImplementation.SearchingAndSorting.Searching.BinarySearch;

public class FindTheInsertPosition {
    public int findThePositionToBeInserted(int[] nums, int target)
    {
        int insertIndex = nums.length;
        int left = 0;
        int right = nums.length-1;
        while (left <= right)
        {
            int mid = left + ((right - left)/2);
            if (nums[mid] >= target)
            {
                insertIndex = mid;
                right = mid-1;
            }
            else {
                left = mid+1;
            }
        }
        return insertIndex;
    }

    public static void main(String[] args)
    {
        FindTheInsertPosition find = new FindTheInsertPosition();
        
        int insertPosition = find.findThePositionToBeInserted(new int[]{1, 3, 5, 6}, 9);

        System.out.println("The position to be inserted is : " + insertPosition);
    }
}
