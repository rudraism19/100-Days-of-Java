import java.util.Scanner;
public class swap {
    public static void main(String[] args){
        System.out.println("this is a program to swap two numbers\n\n");
        Scanner input = new Scanner(System.in);
        System.out.print("enter the first number\n");
        int a = input.nextInt();
        System.out.print("enter the second number\n");
        int b = input.nextInt();
        int c = a;
        a = b;
        b = c;
        System.out.println("first number: " + a);
        System.out.println("second number: " + b);
        
        
    }
}
