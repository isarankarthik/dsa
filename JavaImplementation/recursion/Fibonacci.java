package JavaImplementation.recursion;

public class Fibonacci {
    public static int findFibonacciSum(int num) 
    {
        if (num == 0)
            return 0;
        if (num == 1)
            return 1;
        return findFibonacciSum(num - 1) + findFibonacciSum(num - 2);
    }

    public static void main(String[] args)
    {
        int fibonacciSumNumber = 5;
        int fibonacciSum = findFibonacciSum(fibonacciSumNumber);
        System.out.println("The fibonacci sum is:" + fibonacciSum);
    }
}
