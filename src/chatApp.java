/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */

/**
 *
 * @author noxid
 */

import javax.swing.JOptionPane;

public class chatApp {

    
    // Checks Username 
    public static boolean checkUserName(String username) {
        //Checks if username contains an underscore and is less than 5 characters long 
        if (username.contains("_") && username.length() <= 5) {
            return true;
        } else {
            return false;
        }
    }

    
    // Checks Password 
    public static boolean checkPassword(String password) {

        // Check if the password is at least 8 characters long
        if (password.length() < 8) {
            return false;
        }

        // Checking for a capital letter
        boolean capital = false;
        // Goes through each letter in the password checking if there is a capital letter
        for (int i = 0; i < password.length(); i++) {
            if (Character.isUpperCase(password.charAt(i))) {
                capital = true;
            }
        }

        // Checking for a number
        boolean num = false;
        // Goes through each letter in the password checking if there is a number
        for (int i = 0; i < password.length(); i++) {
            if (Character.isDigit(password.charAt(i))) {
                num = true;
            }
        }

        // Checking for special character
        boolean SpecialChar = false;
        // Goes through each letter in the password checking if there is a special character
        for (int i = 0; i < password.length(); i++) {
            if ("!@#$%^&*()_+-=[]{}|;':\",./<>?".contains(String.valueOf(password.charAt(i)))) {
                SpecialChar = true;
            }
        }

        // It checks all Captial letters, Numbers and Special characters
        if (capital && num && SpecialChar) {
            return true;
        } else {
            return false;
        }
    }


    public static void main(String[] args) {

        // Sign in to app 
        String firstName = JOptionPane.showInputDialog("Enter your first name:");
        String lastName = JOptionPane.showInputDialog("Enter your last name:");
        String username = JOptionPane.showInputDialog("Enter a username:");
        String password = JOptionPane.showInputDialog("Enter a password:");
        
        // starts empty then is filled by successfuly captured or a verification check 
        String registrationMessage = "";

        // Checks username
        if (checkUserName(username)) {
            registrationMessage += "Username successfully captured.\n";
        } else {
            registrationMessage += "Username is not made correctly "
                    + "please make sure that your username contains "
                    + "an underscore and is no more than five characters in length.\n";
        }

        // Checks password
        if (checkPassword(password)) {
            registrationMessage += "Password successfully captured.";
        } else {
            registrationMessage += "Password is not made coreectly "
                    + "please make sure that the password contains"
                    + "at least eight characters, a capital letter, a number and a special character.";
        }

        // Show registration results
        JOptionPane.showMessageDialog(null, registrationMessage,
                "Registration Feature", JOptionPane.INFORMATION_MESSAGE);
    }
}