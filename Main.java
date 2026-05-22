import java.util.Scanner;


public class Main {
    public static void main(String[] args){
        //Compund interest calculator
        Scanner scanner = new Scanner(System.in);

        double principal;
        double rate; 
        int years;
        int timesCompounded;
        double amount;

        System.out.print("Enter pricipal amount: ");
        principal = scanner.nextDouble();

        System.out.print("Enter the interest rate (in %): ");
        rate = scanner.nextDouble() / 100;

        System.out.print("Enter number of times compunded a year: ");
        timesCompounded = scanner.nextInt();

        System.out.print("Enter number of years: ");
        years = scanner.nextInt();

        amount = principal * Math.pow(1 + rate/timesCompounded, timesCompounded * years);

        System.out.printf("the amount after %d years is %.2f", years, amount);


        scanner.close();

    }
}