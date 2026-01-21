import java.util.Scanner;

public class MortageCal {
    public static void main(String[] args) {
        int MONTHS_IN_YEAR = 12;
        int PERCENT = 100;

        Scanner scanner = new Scanner(System.in);
        System.out.print("PRINCIPLE :");
        int P = scanner.nextInt();

        scanner.nextLine();

        System.out.print("Monthly Intrest Rate:");
        double r = scanner.nextDouble();

        scanner.nextLine();

        System.out.println("Number of Payments:");
        int n = scanner.nextInt();

        scanner.nextLine();

        double mortage = (P *r * Math.pow((1 + r), n) / (Math.pow((1 + r), n) - 1) );
        System.out.print("Mortage :" + mortage);
        double m = scanner.nextDouble();

    }
    
}
