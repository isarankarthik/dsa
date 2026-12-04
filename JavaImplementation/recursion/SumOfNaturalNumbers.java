package JavaImplementation.recursion;

public class SumOfNaturalNumbers {
    public static int findRecursiveSum(int num)
    {
        if (num == 1)
            return 1;
        return num + findRecursiveSum(num - 1);
    }

    public static void main(String[] args)
    {

        int summation = findRecursiveSum(10);

        System.out.println("Sum of natural numbers till 10 is:" + summation);
    }
}
