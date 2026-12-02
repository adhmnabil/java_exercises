package com.amigoscode._1_beginners;

/**
 * Exercise: Type Casting
 *
 * Learn how to convert between different data types in Java.
 * Widening (implicit): smaller type -> larger type (e.g., int -> double)
 * Narrowing (explicit): larger type -> smaller type (e.g., double -> int)
 */
public class _3_TypeCasting {

    public static void main(String[] args) {

        // TODO: 1 - Widen an int to a double (implicit casting)
        // Declare an int variable with any value, then assign it to a double variable.
        // Print both variables to see the result.

        int age = 25;
        double ageDouble = age;
        System.out.println("ageDouble: " + ageDouble);
        // TODO: 2 - Narrow a double to an int (explicit casting)
        // Declare a double variable (e.g., 9.78), then cast it to an int.
        // Print both variables to see what happens to the decimal part.

        double price = 9.99;
        int priceInt = (int) price;
        System.out.println("priceInt: " + priceInt);
        // TODO: 3 - Cast an int to a char to get the character it represents
        // Hint: int value 65 corresponds to 'A' in ASCII
        // Print the resulting char.

        int ascii = 65;
        char asciiChar = (char) ascii;
        System.out.println("asciiChar: " + asciiChar);
        // TODO: 4 - Cast a char to an int to get its ASCII value
        // Hint: char 'Z' has an ASCII value of 90
        // Print the resulting int.

        char charZ = 'Z';
        int charZInt = (int) charZ;
        System.out.println("charZInt: " + charZInt);
        // TODO: 5 - Convert a String "42" to an int using Integer.parseInt()
        // Declare a String variable with the value "42", then parse it to an int.
        // Print the result.

        String string42 = "42";
        int string42Int = Integer.parseInt(string42);
        System.out.println("string42Int: " + string42Int);
        // TODO: 6 - Convert an int 42 to a String using String.valueOf()
        // Declare an int variable with the value 42, then convert it to a String.
        // Print the result.
        int int42 = 42;
        String int42String = (String) int42;
        System.out.println("int42String: " + int42String);
    }
}