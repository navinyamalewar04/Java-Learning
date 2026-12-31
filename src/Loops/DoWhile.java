package Loops;


import java.util.Scanner;


public class DoWhile {
    public static void main(String[] args){

        //Positive Number check

        Scanner input= new Scanner(System.in);

        int number;

        do {
            System.out.println("Enter Positive Number");
             number=input.nextInt();

        }while(number<=0);
        System.out.println("You Entered"+number);

        
    }
}
