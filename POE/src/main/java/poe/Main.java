/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package poe;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);
        Login login = new Login();

        String username;
        String password;
        String phone;
        String firstName;
        String lastName;

        System.out.println("=== REGISTER ===");

        System.out.print("Enter first name: ");
        firstName = input.nextLine();

        System.out.print("Enter last name: ");
        lastName = input.nextLine();

        // LOOP UNTIL CORRECT REGISTRATION
        while (true) {

            System.out.print("Enter username: ");
            username = input.nextLine();

            System.out.print("Enter password: ");
            password = input.nextLine();

            System.out.print("Enter cell phone (+27...): ");
            phone = input.nextLine();

            String result = login.registerUser(username, password, phone);
            System.out.println(result);

            if (result.equals("User successfully registered.")) {
                break;
            }

            System.out.println("Please try again...\n");
        }

        System.out.println("\n=== LOGIN ===");

        // LOOP UNTIL LOGIN SUCCESS
        while (true) {

            System.out.print("Enter username: ");
            String loginUser = input.nextLine();

            System.out.print("Enter password: ");
            String loginPass = input.nextLine();

            boolean success = login.loginUser(loginUser, loginPass);

            System.out.println(login.returnLoginStatus(success, firstName, lastName));

            if (success) {
                break;
            }

            System.out.println("Try again...\n");
        }

        input.close();
    }
}
