package com.pluralsight;

import java.util.Scanner;

public class FullNameParser {
    static void main() {
        Scanner scanner = new Scanner(System.in);

        // user input
        String fullName;

        // what I need
        String firstName;
        String middleName = "";
        String lastName;

        System.out.print("Pleas enter your name: ");
        fullName = scanner.nextLine().trim();

        String[] names = fullName.split("\\s+");
        if (names.length == 3) {
            firstName = names[0];
            middleName = names[1];
            lastName = names[2];
        } else {
            firstName = names[0];
            lastName = names[1];
        }

        System.out.printf("First name: %s", firstName);
        System.out.println();
        if (middleName.isEmpty()){
            System.out.println("Middle name: (none)");
        } else {
            System.out.printf("Middle name: %s", middleName);
            System.out.println();
        }
        System.out.printf("Last name: %s", lastName);
    }
}
