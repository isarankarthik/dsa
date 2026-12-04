package JavaImplementation.recursion;

public class PowerOfTwo {
    public static boolean findPowerOfTwo(int num)
    {
        if (num == 1)
            return true;
        if (num % 2 != 0 || num < 1)
            return false;
        return findPowerOfTwo(num / 2);
    }

    public static void main(String[] args)
    {
        int numberToBeChecked = 5;
        boolean isPowerOfTwo = findPowerOfTwo(numberToBeChecked);
        System.out.println("The output is:" + isPowerOfTwo);
    }
}
