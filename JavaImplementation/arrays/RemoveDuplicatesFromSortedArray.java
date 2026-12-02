package JavaImplementation.arrays;

class FindDuplicates
{
    public int findDuplicateFromAnArray(int[] nums)
    {
        int duplicateCount = 0;
        int j = 0;
        for (int i = 0; i<nums.length; i++)
        {
            if (nums[j] != nums[i]) {
                j++;
                duplicateCount++;
                nums[j] = nums[i];
            }
        }
        return duplicateCount + 1;
    }
}

public class RemoveDuplicatesFromSortedArray {
    public static void main(String[] args)
    {
        FindDuplicates dup = new FindDuplicates();

        int originalCount = dup.findDuplicateFromAnArray(new int[] { 0, 0, 1, 1, 1, 2, 2, 3, 3, 4 });

        System.out.println("The original element count is:" + originalCount);
    }
}
