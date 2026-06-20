  import java.util.Scanner;

public class input{
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("what is your name?");
        String name = input.nextLine();
        System.out.println("hello " + name);
        System.out.print("what is your age ");
        int age = input.nextInt();
        System.out.println("you are " + age + " years old");
    }
    
}
