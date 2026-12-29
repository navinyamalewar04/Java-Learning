package basics;

//import java.util.Scanner;
//
//public class Conditiional {
//
//    public static void main(String[]args){
//        Scanner input=new Scanner(System.in);



//        System.out.println("Enter Your Bill");
//        int bill=input.nextInt();
//
//        if(bill>100){
//            System.out.println("big spender! You got a Gift");
//        }


        //voting Eligibility

//        System.out.println("Enter Your Age :");
//        int age=input.nextInt();
//
//        if(age>=18){
//            System.out.println("You are Eligible");
//        }
//        else{
//            System.out.println("You are not Eligiable");
//        }
//



import java.util.Scanner;

public class Conditiional {
    public static void main(String[] args){

        Scanner input=new Scanner(System.in);


        //Score by using conditional statement


        System.out.println("Enter your score : ");
        int score=input.nextInt();

        if (score>=90){
            System.out.println("Grade A");

        }else if (score>=80){
            System.out.println("Grade B");

        }else if (score>=70){
            System.out.println("Grade C");

        }else{
            System.out.println("Grade D");

        }
        System.out.println("Result Procced......");

















    }
}

