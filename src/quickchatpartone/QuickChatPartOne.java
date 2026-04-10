/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package quickchatpartone;

import java.util.Scanner;

/**
 *
 * @author Student
 */
public class QuickChatPartOne {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
    
    Scanner input = new Scanner(System.in);
        Login login = new Login();

        String username, password, phone;
        String firstName, lastName;

        // Get user personal info
        System.out.print("Enter first name: ");
        firstName = input.nextLine();

        System.out.print("Enter last name: ");
        lastName = input.nextLine();

        // Registration loop
        String message;

        do {
            System.out.print("Enter username: ");
            username = input.nextLine();

            System.out.print("Enter password: ");
            password = input.nextLine();

            System.out.print("Enter phone number (+27...): ");
            phone = input.nextLine();

            message = login.registerUser(username, password, phone);
            System.out.println(message);

        } while (!message.equals("User successfully registered."));

        // Login
        System.out.println("\n--- LOGIN ---");

        System.out.print("Enter username: ");
        String loginUser = input.nextLine();

        System.out.print("Enter password: ");
        String loginPass = input.nextLine();

        boolean success = login.loginUser(loginUser, loginPass);

        System.out.println(login.returnLoginStatus(success, firstName, lastName));
    }
} 

