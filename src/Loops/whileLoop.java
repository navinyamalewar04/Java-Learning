

package basics;
import java.util.Scanner;

public class whileLoop {
    public static void main(String[] args){

        Scanner input=new Scanner(System.in);

        System.out.println("Enter The Days Of You want: ");
        int TotalDays=input.nextInt();
        int day=1;

        while(day<=TotalDays){
            System.out.println("Day"+day+ "Sales Report Generated");
            day=day+1;

        }
        System.out.println("-------Sales Report Generated-----");




    }
}