package org.example;

import java.util.Scanner;

public class App {
  public static void main(String[] args) {
    Scanner scanner = new Scanner(System.in);
    Converter converter = new Converter();

    System.out.println("Welcome to the Ounce converter\n");

    int ounces = 0;
    boolean valid = false;

    while (!valid) {
      System.out.print("Enter the number of ounces to convert to pounds: ");
      String input = scanner.nextLine().trim();
    
      //if blank input is given
      if (input.isEmpty()) {
          System.out.println("Blank values aren't accepted, enter a number to continue.");
          continue;
      }

      //if non-numeric input is given
      if (!input.matches("-?\\d+")) {
          System.out.println("Value given is not a number, enter a number to continue.");
          continue;
      }

      //converting to int
      ounces = Integer.parseInt(input);
    
      //negative numbers
      if (ounces < 0) {
          System.out.println("Value given should be a positive number, enter a positive number to continue.");
          continue;
      }

      valid = true;
    }

    System.out.println("You entered: " + ounces + " ounces.");
    System.out.println("Converted to pounds (decimal): " + converter.toPounds(ounces));
    System.out.println("Converted to pounds and ounces: " + converter.toPoundsAndOunces(ounces));
    
    // example of converting pounds and ounces back to total ounces
    System.out.println("\nTotal ounces:");
    System.out.println("3 lbs 14 oz = " + converter.toOunces(3, 14));
    System.out.println("Thank you for using the Ounce converter! Exiting.");
  }
}
