package JavaImplementation.arrays;

public class SecondLargestElement {
    public int findSecondLargestElementInArray(int[] nums)
    {
        int maxElement = Integer.MIN_VALUE;
        int secondMaxElement = Integer.MIN_VALUE;
        for (int num : nums)
        {
            if (num > maxElement) {
                secondMaxElement = maxElement;
                maxElement = num;
            }
            else if (num > secondMaxElement && num!= maxElement) {
                secondMaxElement = num;
            }
        }
        return secondMaxElement != Integer.MIN_VALUE ? secondMaxElement : -1;
    }

    public static void main(String[] args) {
        SecondLargestElement sec = new SecondLargestElement();
        int secondLargest = sec.findSecondLargestElementInArray(new int[]{8,8,7,6,5});
        if (secondLargest != -1) {
            System.out.println("The second largest element is : " + secondLargest);
        } else {
            System.out.println("There's no second largest element");
        }
    }
}
