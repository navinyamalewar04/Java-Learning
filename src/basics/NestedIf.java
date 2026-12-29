package basics;
import java.util.Scanner;
public class NestedIf {

    public static void main(String[] args){

        //nested if

        Scanner input=new Scanner(System.in);

        System.out.println("Enter your bill Ammount: ");
        int bill=input.nextInt();

        System.out.println("Are you Member ? True/False:");
        boolean IsMember=input.nextBoolean();

        if(bill>=1000) {
            if (IsMember) {
                System.out.println("Discount Applied");
            } else {
                System.out.println("You are not registered");
            }
        }
            else{
                System.out.println("bill Ammount is less than 1000");

            }





        }




    }

