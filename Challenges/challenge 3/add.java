import java.util.Scanner;

public class add {
    public static void main(String[] args) {
        System.out.println("enter first number"); 
        Scanner num1 = new Scanner(System.in);
        int number1 = num1.nextInt();
        System.out.println("enter second number");  
        Scanner num2 = new Scanner(System.in);
        int number2 = num2.nextInt();
        System.out.println("sum of given numbers is " +(number1 + number2));

    }
     
}
