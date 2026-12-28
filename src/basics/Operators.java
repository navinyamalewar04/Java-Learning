
package basics;

public class Operators {

    public static void main(String[] args) {

        int a = 20;
        int b = 10;

        // 1. Arithmetic Operators
        System.out.println("----- Arithmetic Operators -----");
        System.out.println("Addition: " + (a + b));
        System.out.println("Subtraction: " + (a - b));
        System.out.println("Multiplication: " + (a * b));
        System.out.println("Division: " + (a / b));
        System.out.println("Modulus: " + (a % b));

        // 2. Relational Operators
        System.out.println("\n----- Relational Operators -----");
        System.out.println("a == b: " + (a == b));
        System.out.println("a != b: " + (a != b));
        System.out.println("a > b: " + (a > b));
        System.out.println("a < b: " + (a < b));
        System.out.println("a >= b: " + (a >= b));
        System.out.println("a <= b: " + (a <= b));

        // 3. Logical Operators
        boolean x = true;
        boolean y = false;

        System.out.println("\n----- Logical Operators -----");
        System.out.println("AND: " + (x && y));
        System.out.println("OR: " + (x || y));
        System.out.println("NOT: " + (!x));

        // 4. Assignment Operators
        System.out.println("\n----- Assignment Operators -----");
        int num = 10;

        num += 5;
        System.out.println("After += : " + num);

        num -= 3;
        System.out.println("After -= : " + num);

        num *= 2;
        System.out.println("After *= : " + num);

        num /= 4;
        System.out.println("After /= : " + num);

        num %= 3;
        System.out.println("After %= : " + num);

        // 5. Increment and Decrement
        System.out.println("\n----- Increment/Decrement -----");
        int count = 5;

        System.out.println("Original: " + count);
        System.out.println("Pre-increment: " + (++count));
        System.out.println("Post-increment: " + (count++));
        System.out.println("After increment: " + count);
        System.out.println("Decrement: " + (--count));

    }
}
