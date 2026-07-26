public class ArithmeticCalculator
{
    public static void main(String[] args)
    {
        int choice = 1; // Change this value (1–6) to perform different operations
        int num1 = 20;
        int num2 = 10;
        switch(choice)
        {
            case 1:
                System.out.println("Addition = " + (num1 + num2));
                break;
            case 2:
                System.out.println("Subtraction = " + (num1 - num2));
                break;
            case 3:
                System.out.println("Multiplication = " + (num1 * num2));
                break; 
            case 4:
            if (num2 != 0)
            {
                System.out.println("Division = " + (num1 / num2));
            }
            else
            {
                System.out.println("Division by zero is not allowed.");
            }
            break;
            case 5:
            if (num2 != 0)
            {
                System.out.println("Modulus = " + (num1 % num2));
            }
            else
            {
                System.out.println("Modulus by zero is not allowed.");
            }       
            break;
            case 6:
                System.out.println("Exiting the program...");
            break;
            default:
                System.out.println("Invalid Choice");
        }
    }
}
