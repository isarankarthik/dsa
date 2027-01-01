package JavaImplementation.arrays;

public class MaxConsecutiveOnes {
    public int findMaximumConsecutiveOnes(int[] nums)
    {
        int consecutiveOnes = 0;
        int maxConsecutiveOnes = 0;
        for (int num : nums)
        {
            if (num == 1)
            {
                consecutiveOnes++;
                if (consecutiveOnes > maxConsecutiveOnes)
                {
                    maxConsecutiveOnes = consecutiveOnes;
                }
            }
            else {
                consecutiveOnes = 0;
            }
        }
        return maxConsecutiveOnes;
    }

    public static void main(String[] args) {
        MaxConsecutiveOnes maxOnes = new MaxConsecutiveOnes();

        int maximumOnes = maxOnes.findMaximumConsecutiveOnes(new int[]{1, 1, 0, 0, 1, 1, 1, 0});
        System.out.println("The maximum consecutive ones is: " + maximumOnes);
    }
}
