package JavaImplementation.arrays;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class LeadersInArray {
    public List<Integer> findLeadersInArrayClassicApproach(int[] nums)
    {
        List<Integer> leaderList = new ArrayList<Integer>();
        for (int i = 0; i<nums.length;i++)
        {
            boolean isLeader = true;
            for (int j = i+1;j<nums.length; j++)
            {
                if (nums[j] > nums[i]) {
                    isLeader = false;
                    break;
                }
            }
            if (isLeader) {
                leaderList.add(nums[i]);
            }
        }
        return leaderList;
    }

    public List<Integer> findTheLeaders(int[] nums)
    {
        List<Integer> leaderList = new ArrayList<Integer>();
        // since the right most element in the array is always a leader, we're adding it first and then looping by comparing with it.
        int maxElementFromRight = nums[nums.length-1];
        leaderList.add(maxElementFromRight);
        for (int i = nums.length-2; i>=0;i--)
        {
            if (nums[i] > maxElementFromRight) {
                maxElementFromRight = nums[i];
                leaderList.add(nums[i]);
            }
        }
        Collections.reverse(leaderList);
        return leaderList;
    }

    public static void main(String[] args) {
        LeadersInArray newLeader = new LeadersInArray();

        List<Integer> leaderList1 = newLeader.findLeadersInArrayClassicApproach(new int[] { 1, 2, 5, 3, 1, 2});
        List<Integer> leaderList2 = newLeader.findTheLeaders(new int[]{1, 2, 5, 3, 1, 2});

        System.out.println(leaderList1);
        System.out.println(leaderList2);
    }
}
