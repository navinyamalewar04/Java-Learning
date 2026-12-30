package basics;
import java.util.Scanner;
public class Switchcase {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.println("Enter Payment Method ? UPI/CASH/WALLET/BITCOIN:");
        String PaymentMethod = input.nextLine();

        switch (PaymentMethod) {//CASH //WALLET//UPI//BITCOIN

            case "cash":
                System.out.println("Please Pay At Corner.");
                break;
            case "card":
                System.out.println("Please Insert Your Card");
                break;

            case "UPI":
                System.out.println("Please Scan The QR Code");
                break;
            case "Wallet":
                System.out.println("Redirecting You To Wallet");
                break;


            default:
                System.out.println("Payment Method Not Available");


        }
    }
}
