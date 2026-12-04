package JavaImplementation.recursion;

public class SumOfNaturalNumbers {
    /*
    Since this function is part of this class, it is delcared as static. Else while accessing it from the main function, 
    we'll get error as there's no object defined and it will ask for which class are we trying to. 
    */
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
