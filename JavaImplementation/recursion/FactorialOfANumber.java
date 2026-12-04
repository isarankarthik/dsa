package JavaImplementation.recursion;

public class FactorialOfANumber {
    public static int findFactorial(int num)
    {
        if (num == 0)
            return 1;
        return num * findFactorial(num - 1);
    }

    public static void main(String[] args)
    {
        int number = 5;
        int factorialProduct = findFactorial(number);
        System.out.println("The factorial of "+ number + "is:" + factorialProduct);
    }
}
