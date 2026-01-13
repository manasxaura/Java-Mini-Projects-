package test;

import java.util.Scanner;

public class Project {
    public static void main(String[] args) {
        // MINI PROJECT

        Scanner sc = new Scanner(System.in);
        int myNUmber = (int)(Math.random()*100);
        int userNumber = 0;

        do{
            System.out.println("Guess my number(0-100) : ");
            userNumber = sc.nextInt();

            if (userNumber == myNUmber) {
                System.out.println("WooHoo.. Correct Number!!");
                break;
            }
            else if (userNumber > myNUmber) {
                System.out.println("Your number is too large");
            }
            else {
                System.out.println("Your number is too small");
            }
        } while(userNumber >= 0);

        System.out.print("My Numer was : ");
        System.out.println(myNUmber);

    }
}
