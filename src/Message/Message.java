/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
/**
 *
 * @author noxid
 */
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.Random;

public class Message {
    
    // Stores all sent messages
    public static ArrayList<String> sentMessagesList = new ArrayList<>();
    // Keeps track of how many messages have been sent
    public static int totalMessagesSent = 0;
    
    // Generates a random 10-digit Message ID
    public static String generateMessageID() {
        Random random = new Random();
        String messageID = "";
        // Loops 10 times to make a 10-digit number
        for (int i = 0; i < 10; i++) {
            messageID += random.nextInt(10);
        }
        return messageID;
    }
    
    // Checks Message ID is not more than 10 characters
    public static boolean checkMessageID(String messageID) {
        if (messageID.length() <= 10) {
            return true;
        } else {
            return false;
        }
    }
    
    // Returns the message ID created message
    public static String messageIDCreated(String messageID) {
        if (checkMessageID(messageID)) {
            return "Message ID generated: " + messageID;
        } else {
            return "Message ID exceeds 10 characters.";
        }
    }
    
    // Checks Recipient Cell Phone Number
    // Reuses the regex check from Part 1
    public static String checkRecipientCell(String cellPhone) {
        // Checks if the number starts with +27 and is followed by 9 digits
        if (cellPhone.matches("^\\+27[0-9]{9}$")) {
            return "Cell phone number successfully captured.";
        } else {
            return "Cell phone number is incorrectly formatted or does not "
                    + "contain an international code. Please correct the number and try again.";
        }
    }
    
    // Checks Message Length (must be 250 characters or less)
    public static String checkMessageLength(String message) {
        if (message.length() <= 250) {
            return "Message ready to send.";
        } else {
            // Calculates how many characters over the limit
            int over = message.length() - 250;
            return "Message exceeds 250 characters by " + over + "; please reduce the size.";
        }
    }
    
    // Creates and returns the Message Hash
    // Format: firstTwoOfID:messageNumber:FIRSTWORDLASTWORD (all caps)
    public static String createMessageHash(String messageID, int messageNumber, String message) {
        // Gets the first two characters of the Message ID
        String firstTwo = messageID.substring(0, 2);
        // Splits the message into words
        String[] words = message.trim().split(" ");
        String firstWord = words[0];
        String lastWord = words[words.length - 1];
        // Removes any punctuation from the words
        firstWord = firstWord.replaceAll("[^a-zA-Z]", "");
        lastWord = lastWord.replaceAll("[^a-zA-Z]", "");
        // Builds the hash and converts to uppercase
        String hash = firstTwo + ":" + messageNumber + ":" + firstWord + lastWord;
        return hash.toUpperCase();
    }
    
    // Returns a message based on what the user chose to do
    // 1 = Send, 2 = Disregard, 3 = Store
    public static String SentMessage(int option) {
        if (option == 1) {
            return "Message successfully sent.";
        } else if (option == 2) {
            return "Press 0 to delete the message.";
        } else if (option == 3) {
            return "Message successfully stored.";
        } else {
            return "Invalid option.";
        }
    }
    
    // Returns all messages that have been sent
    public static String printMessages() {
        // Starts empty and gets filled with each message
        String allMessages = "";
        // Loops through every message in the list
        for (int i = 0; i < sentMessagesList.size(); i++) {
            allMessages += sentMessagesList.get(i) + "\n\n";
        }
        return allMessages;
    }
    
    // Returns the total number of messages sent
    public static int returnTotalMessages() {
        return totalMessagesSent;
    }
    
    // Stores a message in a JSON file
    // Research source: https://www.geeksforgeeks.org/java/java-program-to-write-into-a-file/
    // Uses basic file writing to create a JSON formatted entry
    public static void storeMessage(String messageID, String messageHash, 
            String recipient, String message) {
        try {
            // Opens the JSON file in append mode (true means add to file)
            FileWriter fw = new FileWriter("storedMessages.json", true);
            PrintWriter pw = new PrintWriter(fw);
            // Writes the message details in JSON format
            pw.println("{");
            pw.println("  \"messageID\": \"" + messageID + "\",");
            pw.println("  \"messageHash\": \"" + messageHash + "\",");
            pw.println("  \"recipient\": \"" + recipient + "\",");
            pw.println("  \"message\": \"" + message + "\"");
            pw.println("},");
            pw.close();
        } catch (IOException e) {
            System.out.println("Error storing message: " + e.getMessage());
        }
    }
}