package JavaImplementation.arrays;

public class MajorityElement {
    public int findMajorElementInArray(int[] nums)
    {
        int majorElement = 0;
        int majorCount = 0;
        for (int num : nums)
        {
            if (majorCount == 0) majorElement = num;
            majorCount+= num == majorElement ? 1 : -1;
        }
        return majorElement;
    }

    public static void main(String[] args) {
        MajorityElement maj = new MajorityElement();

        int majorElementInArray = maj.findMajorElementInArray(new int[]{ 7, 0, 0, 1, 7, 7, 2, 7, 7});

        System.out.println("The major element is : " + majorElementInArray);
    }
}
