
package basics;

import java.util.Scanner;

public class UserInput {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // String Input
        System.out.print("Enter your name: ");
        String name = sc.nextLine();

        // Integer Input
        System.out.print("Enter your age: ");
        int age = sc.nextInt();

        // Double Input
        System.out.print("Enter your percentage: ");
        double percentage = sc.nextDouble();

        // Float Input
        System.out.print("Enter your height: ");
        float height = sc.nextFloat();

        // Character Input
        System.out.print("Enter your grade: ");
        char grade = sc.next().charAt(0);

        // Display User Information
        System.out.println("\n----- User Information -----");

        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
        System.out.println("Percentage: " + percentage);
        System.out.println("Height: " + height);
        System.out.println("Grade: " + grade);

        sc.close();
    }
}
