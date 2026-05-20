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
        boolean specialChar = false;
        // Goes through each letter in the password checking if there is a special character
        for (int i = 0; i < password.length(); i++) {
            if ("!@#$%^&*()_+-=[]{}|;':\",./<>?".contains(String.valueOf(password.charAt(i)))) {
                specialChar = true;
            }
        }
        // It checks all Captial letters, Numbers and Special characters
        if (capital && num && specialChar) {
            return true;
        } else {
            return false;
        }
    }

    public static boolean checkCellPhoneNumber(String cellPhone) {
        // Checks if the number starts with +27 and is followed by 9 digits
        if (cellPhone.matches("^\\+27[0-9]{9}$")) {
            return true;
        } else {
            return false;
        }
    }
    
    // Checks Login
    // Compares the entered username and password with the registered ones
    public static boolean loginUser(String registeredUsername, String registeredPassword, 
            String enteredUsername, String enteredPassword) {
        // Checks if both the username and password match
        if (registeredUsername.equals(enteredUsername) && registeredPassword.equals(enteredPassword)) {
            return true;
        } else {
            return false;
        }
    }
    
    // If login is successful it welcomes the user with their name
    // If login fails it tells the user to try again
    public static String logIn(boolean loginSuccess, String firstName, String lastName) {
        if (loginSuccess) {
            return "Welcome " + firstName + ", " + lastName + " it is great to see you again.";
        } else {
            return "Username or password incorrect, please try again.";
        }
    }
    
    // Returns the username message for testing
    public static String returnUsernameMessage(String username) {
        if (checkUserName(username)) {
            return "Username successfully captured.";
        } else {
            return "Username is not correctly formatted, please ensure that your username contains "
                    + "an underscore and is no more than five characters in length.";
        }
    }
    
    // Returns the password message for testing
    public static String returnPasswordMessage(String password) {
        if (checkPassword(password)) {
            return "Password successfully captured.";
        } else {
            return "Password is not correctly formatted, please ensure that the password contains "
                    + "at least eight characters, a capital letter, a number, and a special character.";
        }
    }
    
    // Returns the cell phone message for testing
    public static String returnCellPhoneMessage(String cellPhone) {
        if (checkCellPhoneNumber(cellPhone)) {
            return "Cell number successfully captured.";
        } else {
            return "Cell number is incorrectly formatted or does not contain an international code, "
                    + "please correct the number and try again.";
        }
    }
    
    public static void main(String[] args) {
        // Sign in to app 
        String firstName = JOptionPane.showInputDialog("Enter your first name:");
        String lastName = JOptionPane.showInputDialog("Enter your last name:");
        String username = JOptionPane.showInputDialog("Enter a username:");
        String password = JOptionPane.showInputDialog("Enter a password:");
        String cellPhone = JOptionPane.showInputDialog("Enter your cell phone number (e.g. +27831234567):");
        
        // starts empty then is filled by successfuly captured or a verification check 
        String registrationMessage = "";
        boolean registrationSuccess = true;
        // Checks username
        if (checkUserName(username)) {
            registrationMessage += "Username successfully captured.\n";
        } else {
            registrationMessage += "Username is not made correctly "
                    + "please make sure that your username contains "
                    + "an underscore and is no more than five characters in length.\n";
            registrationSuccess = false;
        }
        // Checks password
        if (checkPassword(password)) {
            registrationMessage += "Password successfully captured.\n";
        } else {
            registrationMessage += "Password is not made correctly "
                    + "please make sure that the password contains "
                    + "at least eight characters, a capital letter, a number and a special character.\n";
            registrationSuccess = false;
        }
        // Checks cell phone number
        if (checkCellPhoneNumber(cellPhone)) {
            registrationMessage += "Cell phone number successfully added.";
        } else {
            registrationMessage += "Cell phone number incorrectly formatted "
                    + "or does not contain international code.";
            registrationSuccess = false;
        }
        // Show registration results
        JOptionPane.showMessageDialog(null, registrationMessage,
                "Registration Feature", JOptionPane.INFORMATION_MESSAGE);
        
        // Only allows login if the registration was successful
        if (registrationSuccess) {
            String loginUsername = JOptionPane.showInputDialog("Enter your username to login:");
            String loginPassword = JOptionPane.showInputDialog("Enter your password to login:");
            
            // Checks if the login details match the registered details
            boolean loginSuccess = loginUser(username, password, loginUsername, loginPassword);
            // Gets the login message
            String loginMessage = logIn(loginSuccess, firstName, lastName);
            
            // Shows the login details
            JOptionPane.showMessageDialog(null, loginMessage,
                    "Login Feature", JOptionPane.INFORMATION_MESSAGE);
        }
    }
}