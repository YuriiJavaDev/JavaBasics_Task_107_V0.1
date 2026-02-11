package com.yurii.pavlenko;

/**
 * PersonalGreeter: Handles personalized user greetings.
 * This class demonstrates a static method that takes a user's name
 * as a parameter and prints a warm welcome message.
 */
public class PersonalGreeter {
    public static void main(String[] args) {
        // Calling the static method with the argument "Anna"
        welcomeNewUser("Anna");
    }

    /**
     * Welcomes a new user by printing a personalized phrase.
     */
    public static void welcomeNewUser(String userName) {
        // Output the greeting message concatenated with the user's name
        System.out.println("We welcome you, " + userName + "!");
    }
}