
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.Random;
import java.util.Scanner;

public class Message {
    
   
    // Stores all sent messages (full details)
    public static ArrayList<String> sentMessagesList = new ArrayList<>();
    // Keeps track of how many messages have been sent
    public static int totalMessagesSent = 0;
    

    // Contains all the messages that were disregarded
    public static ArrayList<String> disregardedMessagesList = new ArrayList<>();
    // Contains all the stored messages (read from the JSON file)
    public static ArrayList<String> storedMessagesList = new ArrayList<>();
    // Contains all the message hashes
    public static ArrayList<String> messageHashList = new ArrayList<>();
    // Contains all the message IDs
    public static ArrayList<String> messageIDList = new ArrayList<>();
    
    // Parallel arrays for SENT messages (used for option 4a and the unit tests)
    public static ArrayList<String> sentSenderList = new ArrayList<>();
    public static ArrayList<String> sentRecipientList = new ArrayList<>();
    public static ArrayList<String> sentIDList = new ArrayList<>();
    public static ArrayList<String> sentHashList = new ArrayList<>();
    public static ArrayList<String> sentMessageContentList = new ArrayList<>();
    
    // Parallel arrays for STORED messages (used for options 4b-f)
    // These are filled by readStoredMessages() from the JSON file
    public static ArrayList<String> storedIDList = new ArrayList<>();
    public static ArrayList<String> storedHashList = new ArrayList<>();
    public static ArrayList<String> storedRecipientList = new ArrayList<>();
    public static ArrayList<String> storedMessageList = new ArrayList<>();
    
    // Tracks the currently logged in user (used as sender)
    public static String currentUser = "";
    
 
    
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
    
  
        storedIDList.clear();
        storedHashList.clear();
        storedRecipientList.clear();
        storedMessageList.clear();
        storedMessagesList.clear();
        
        try {
            File file = new File("storedMessages.json");
            // If the file doesn't exist there's nothing to read
            if (!file.exists()) {
                return;
            }
            Scanner scanner = new Scanner(file);
            // Goes through each line and picks out the values
            while (scanner.hasNextLine()) {
                String line = scanner.nextLine().trim();
                if (line.startsWith("\"messageID\"")) {
                    storedIDList.add(extractValue(line));
                } else if (line.startsWith("\"messageHash\"")) {
                    storedHashList.add(extractValue(line));
                } else if (line.startsWith("\"recipient\"")) {
                    storedRecipientList.add(extractValue(line));
                } else if (line.startsWith("\"message\"")) {
                    storedMessageList.add(extractValue(line));
                }
            }
            scanner.close();
            
            // Also fill the general storedMessagesList with combined details
            for (int i = 0; i < storedIDList.size(); i++) {
                String full = "Message ID: " + storedIDList.get(i) + "\n"
                        + "Message Hash: " + storedHashList.get(i) + "\n"
                        + "Recipient: " + storedRecipientList.get(i) + "\n"
                        + "Message: " + storedMessageList.get(i);
                storedMessagesList.add(full);
            }
        } catch (IOException e) {
            System.out.println("Error reading stored messages: " + e.getMessage());
        }
    }
    
    
    private static String extractValue(String line) {
        int colonPos = line.indexOf(":");
        // Finds the first quote after the colon (start of the value)
        int firstQuote = line.indexOf("\"", colonPos);
        // Finds the last quote on the line (end of the value)
        int lastQuote = line.lastIndexOf("\"");
        if (firstQuote != -1 && lastQuote != -1 && lastQuote > firstQuote) {
            return line.substring(firstQuote + 1, lastQuote);
        }
        return "";
    }
    
    // OPTION 4a - Display sender and recipient of all sent messages
    public static String displaySendersAndRecipients() {
        if (sentSenderList.isEmpty()) {
            return "No messages have been sent yet.";
        }
        String result = "Sender and Recipient of all sent messages:\n\n";
        for (int i = 0; i < sentSenderList.size(); i++) {
            result += "Sender: " + sentSenderList.get(i) + "\n";
            result += "Recipient: " + sentRecipientList.get(i) + "\n\n";
        }
        return result;
    }
    
    // OPTION 4b - Display the longest stored message (menu version, formatted)
    public static String longestStoredMessage() {
        if (storedMessageList.isEmpty()) {
            return "No stored messages found.";
        }
        String longest = storedMessageList.get(0);
        for (int i = 1; i < storedMessageList.size(); i++) {
            if (storedMessageList.get(i).length() > longest.length()) {
                longest = storedMessageList.get(i);
            }
        }
        return "Longest stored message:\n" + longest;
    }
    
    // OPTION 4c - Search for a message ID and display recipient and message
    public static String searchByMessageID(String id) {
        // Check sent messages first
        int index = sentIDList.indexOf(id);
        if (index != -1) {
            return "Recipient: " + sentRecipientList.get(index) + "\n"
                    + "Message: " + sentMessageContentList.get(index);
        }
        // Then check stored messages
        index = storedIDList.indexOf(id);
        if (index != -1) {
            return "Recipient: " + storedRecipientList.get(index) + "\n"
                    + "Message: " + storedMessageList.get(index);
        }
        return "Message ID " + id + " not found.";
    }
    
    // OPTION 4d - Search for all messages sent or stored for a particular recipient
    public static String searchByRecipient(String recipient) {
        String result = "Messages for " + recipient + ":\n\n";
        boolean found = false;
        // Check sent messages
        for (int i = 0; i < sentRecipientList.size(); i++) {
            if (sentRecipientList.get(i).equals(recipient)) {
                result += sentMessageContentList.get(i) + "\n\n";
                found = true;
            }
        }
        // Check stored messages
        for (int i = 0; i < storedRecipientList.size(); i++) {
            if (storedRecipientList.get(i).equals(recipient)) {
                result += storedMessageList.get(i) + "\n\n";
                found = true;
            }
        }
        if (!found) {
            return "No messages found for recipient " + recipient + ".";
        }
        return result;
    }
    
   
    public static String deleteByHash(String hash) {
        // Look in stored messages first
        int index = storedHashList.indexOf(hash);
        if (index != -1) {
            String deletedMessage = storedMessageList.get(index);
            storedIDList.remove(index);
            storedHashList.remove(index);
            storedRecipientList.remove(index);
            storedMessageList.remove(index);
            if (index < storedMessagesList.size()) {
                storedMessagesList.remove(index);
            }
            rewriteStoredMessagesFile();
            return "Message: \"" + deletedMessage + "\" successfully deleted.";
        }
        // Then look in sent messages
        index = sentHashList.indexOf(hash);
        if (index != -1) {
            String deletedMessage = sentMessageContentList.get(index);
            sentIDList.remove(index);
            sentHashList.remove(index);
            sentRecipientList.remove(index);
            sentMessageContentList.remove(index);
            sentSenderList.remove(index);
            if (index < sentMessagesList.size()) {
                sentMessagesList.remove(index);
            }
            return "Message: \"" + deletedMessage + "\" successfully deleted.";
        }
        return "Message with hash " + hash + " not found.";
    }
    
    // OPTION 4f - Display a full report of all stored messages (used in menu)
    public static String displayStoredReport() {
        if (storedIDList.isEmpty()) {
            return "No stored messages to report.";
        }
        String report = "===== STORED MESSAGES REPORT =====\n\n";
        for (int i = 0; i < storedIDList.size(); i++) {
            report += "Message " + (i + 1) + ":\n";
            report += "Message ID: " + storedIDList.get(i) + "\n";
            report += "Message Hash: " + storedHashList.get(i) + "\n";
            report += "Recipient: " + storedRecipientList.get(i) + "\n";
            report += "Message: " + storedMessageList.get(i) + "\n";
            report += "----------------------------------\n";
        }
        return report;
    }
    
    // Rewrites the JSON file from the current arrays (used after delete)
    public static void rewriteStoredMessagesFile() {
        try {
            // false = overwrite the file instead of appending
            FileWriter fw = new FileWriter("storedMessages.json", false);
            PrintWriter pw = new PrintWriter(fw);
            for (int i = 0; i < storedIDList.size(); i++) {
                pw.println("{");
                pw.println("  \"messageID\": \"" + storedIDList.get(i) + "\",");
                pw.println("  \"messageHash\": \"" + storedHashList.get(i) + "\",");
                pw.println("  \"recipient\": \"" + storedRecipientList.get(i) + "\",");
                pw.println("  \"message\": \"" + storedMessageList.get(i) + "\"");
                pw.println("},");
            }
            pw.close();
        } catch (IOException e) {
            System.out.println("Error rewriting file: " + e.getMessage());
        }
    }
    
    public static String getLongestMessage() {
        String longest = "";
        for (int i = 0; i < sentMessageContentList.size(); i++) {
            if (sentMessageContentList.get(i).length() > longest.length()) {
                longest = sentMessageContentList.get(i);
            }
        }
        for (int i = 0; i < storedMessageList.size(); i++) {
            if (storedMessageList.get(i).length() > longest.length()) {
                longest = storedMessageList.get(i);
            }
        }
        return longest;
    }
    
    // Returns just the message text for a given ID (searches sent + stored)
    public static String getMessageByID(String id) {
        int index = sentIDList.indexOf(id);
        if (index != -1) {
            return sentMessageContentList.get(index);
        }
        index = storedIDList.indexOf(id);
        if (index != -1) {
            return storedMessageList.get(index);
        }
        return "Message ID not found.";
    }
    
    // Returns all messages for a recipient as a single string (sent + stored)
    // Each message is wrapped in quotes and separated by a space
    public static String getMessagesForRecipient(String recipient) {
        String result = "";
        for (int i = 0; i < sentRecipientList.size(); i++) {
            if (sentRecipientList.get(i).equals(recipient)) {
                if (!result.isEmpty()) result += " ";
                result += "\"" + sentMessageContentList.get(i) + "\"";
            }
        }
        for (int i = 0; i < storedRecipientList.size(); i++) {
            if (storedRecipientList.get(i).equals(recipient)) {
                if (!result.isEmpty()) result += " ";
                result += "\"" + storedMessageList.get(i) + "\"";
            }
        }
        if (result.isEmpty()) {
            return "No messages found for " + recipient + ".";
        }
        return result;
    }
    
    // Returns a report of all sent messages including Hash, Recipient, Message
    public static String displayReport() {
        if (sentIDList.isEmpty()) {
            return "No sent messages to report.";
        }
        String report = "===== SENT MESSAGES REPORT =====\n\n";
        for (int i = 0; i < sentIDList.size(); i++) {
            report += "Message Hash: " + sentHashList.get(i) + "\n";
            report += "Recipient: " + sentRecipientList.get(i) + "\n";
            report += "Message: " + sentMessageContentList.get(i) + "\n\n";
        }
        return report;
    }
    
    // Resets every array - useful for unit tests so they don't interfere
    public static void resetArrays() {
        sentMessagesList.clear();
        disregardedMessagesList.clear();
        storedMessagesList.clear();
        messageHashList.clear();
        messageIDList.clear();
        sentSenderList.clear();
        sentRecipientList.clear();
        sentIDList.clear();
        sentHashList.clear();
        sentMessageContentList.clear();
        storedIDList.clear();
        storedHashList.clear();
        storedRecipientList.clear();
        storedMessageList.clear();
        totalMessagesSent = 0;
    }
}