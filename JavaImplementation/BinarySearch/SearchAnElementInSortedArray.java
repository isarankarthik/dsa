package JavaImplementation.BinarySearch;

public class SearchAnElementInSortedArray {
    public int findTheElement(int[] nums, int target)
    {
        int left = 0;
        int right = nums.length -1;
        while (left <= right)
        {
            int mid = left + ((right-left)/2);
            if (nums[mid] == target) return mid;
            else if (nums[mid] > target) right = mid-1;
            else {
                left = mid+1;
            }
        }
        return -1;
    }

    public static void main(String[] args) {
        SearchAnElementInSortedArray searchElement = new SearchAnElementInSortedArray();

        int result = searchElement.findTheElement(new int[]{-1,0,3,5,9,12}, 9);

        if (result != -1) {
            System.out.println("The element is at the location: " + result);
        }
        else {
            System.out.println("The element is not found");
        }
    }
}
