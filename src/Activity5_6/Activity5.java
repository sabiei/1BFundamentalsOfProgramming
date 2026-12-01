package Activity5_6;

import java.util.Scanner;
import java.util.InputMismatchException; // import the specific exception

public class Activity5 {
    public static void main(String[] args) {
        String name;
        int age;
        Scanner inputDevice = new Scanner(System.in);

        try {
            // Read the name as text
            System.out.print("Please enter your name: ");
            name = inputDevice.nextLine();

            // Read the age as a number
            System.out.print("Please enter your age: ");
            // If the user types text instead of a number, it throws an error here
            age = inputDevice.nextInt();

            // This only prints if the age was entered correctly
            System.out.println("Your name is " + name + " and you are " + age + " years old.");

        } catch (InputMismatchException e) {
            // Catches the crash and shows a friendly error message instead
            System.out.println("Error: Age must be a whole number.");
        } finally {
            // Always runs, closes the scanner to prevent memory leaks
            inputDevice.close();
        }
    }
}
