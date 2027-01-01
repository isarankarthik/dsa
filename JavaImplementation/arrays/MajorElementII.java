package JavaImplementation.arrays;

import java.util.ArrayList;
import java.util.List;

public class MajorElementII {
    public List<Integer> findTheMajorElements(int[] nums)
    {
        List<Integer> leaderList = new ArrayList<Integer>();
        int count1 = 0 , count2 = 0, cand1 = 0, cand2 = 0;
        // as per the Boyer Moore Voting Algorithm, we're finding the max elements occurring. Post that we're taking the actual count of the elements and verifying.
        for (int num : nums)
        {
            if (cand1 == num) {
                count1++;
            } else if (cand2 == num) {
                count2++;
            } else if (count1 == 0) {
                cand1 = num;
                count1++;
            } else if (count2 == 0) {
                cand2 = num;
                count2++;
            }
        }

        count1 = 0;
        count2 = 0;

        for (int num : nums)
        {
            if (num == cand1) count1++;
            else if (num == cand2) count2++;
        }

        if (count1 > (nums.length/3)) leaderList.add(cand1);

        if (count2 > (nums.length/3)) leaderList.add(cand2);

        return leaderList;
        
    }

    public static void main(String[] args)
    {
        MajorElementII maj = new MajorElementII();

        List<Integer> majorElementList = maj.findTheMajorElements(new int[]{1, 2, 1, 1, 3, 2});
        System.out.println("The major element list is : " + majorElementList);
    }
}
