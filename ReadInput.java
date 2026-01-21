import java.util.Scanner;

public class ReadInput {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("age :");
        byte age = scanner.nextByte();
        System.out.println("Your age is " + age );
        scanner.nextLine();
        System.out.print("Name :");
        String name = scanner.nextLine().trim(); //next for single letter 
        System.out.println("Your name is " + name);
    }
    
}
