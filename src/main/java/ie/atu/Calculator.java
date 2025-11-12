package ie.atu;

public class Calculator {
    public int add(int firstNum, int secondNum) //Method to add two integers
    {
        //checks if either number is too large
        if(firstNum >= Integer.MAX_VALUE || secondNum >= Integer.MAX_VALUE) {
            throw new ArithmeticException("Number cannot be greater than or equal to Integer.MAX_VALUE");

        }
        return firstNum + secondNum;
    }

    public int subtract(int firstNum, int secondNum) //Method to subtract one integer from another
    {
        //checks if either number is too small
        if(firstNum <= Integer.MIN_VALUE || secondNum <= Integer.MIN_VALUE) {
            throw new ArithmeticException("Number cannot be less than or equal to Integer.MIN_VALUE");
        }
        return firstNum - secondNum;
    }

    public int multiply(int firstNum, int secondNum) //Method to multiply two integers
    {
        //Check if either number is too large
        if(firstNum >= Integer.MAX_VALUE || secondNum >= Integer.MAX_VALUE) {
            throw new ArithmeticException("Number cannot be greater than or equal to Integer.MAX_VALUE");
        }
        return firstNum * secondNum;
    }

    public int divide(int firstNum, int secondNum) //Method to divide one integer by another
    {
        // Check if either number is zero
        if(firstNum == 0 || secondNum == 0)
        {
            throw new ArithmeticException("Number cannot divide by 0");
        }
        return firstNum / secondNum;
    }
}
