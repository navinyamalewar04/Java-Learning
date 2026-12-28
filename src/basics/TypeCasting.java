
package basics;

public class TypeCasting {

    public static void main(String[] args) {

        // 1. Widening Casting (Automatic)
        System.out.println("----- Widening Casting -----");

        int myInt = 100;

        double myDouble = myInt;

        System.out.println("Integer value: " + myInt);
        System.out.println("Double value: " + myDouble);

        // 2. Narrowing Casting (Manual)
        System.out.println("\n----- Narrowing Casting -----");

        double price = 99.99;

        int convertedPrice = (int) price;

        System.out.println("Original double: " + price);
        System.out.println("Converted integer: " + convertedPrice);

        // 3. Character to Integer
        System.out.println("\n----- Character Casting -----");

        char letter = 'A';

        int asciiValue = letter;

        System.out.println("Character: " + letter);
        System.out.println("Numeric value: " + asciiValue);

        // 4. Integer to Character
        int number = 66;

        char character = (char) number;

        System.out.println("Integer: " + number);
        System.out.println("Character: " + character);

    }
}

