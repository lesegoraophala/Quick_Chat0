/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.quick_chatpart;

import java.util.ArrayList;
import java.util.Random;

/**
 *
 * @author Student
 */
public class Message {
    
private final String messageID;
    private final int messageNumber;
    private final String recipient;
    private final String messageText;

    static ArrayList<String> sentMessages = new ArrayList<>();

    // Constructor
    public Message(int messageNumber, String recipient, String messageText) {

        this.messageNumber = messageNumber;
        this.recipient = recipient;
        this.messageText = messageText;

        // Generate random Message ID
        Random rand = new Random();
        this.messageID = String.valueOf(1000000000L + 
                (long)(rand.nextDouble() * 8999999999L));
    }

    // Check Message ID
    public boolean checkMessageID() {
        return messageID.length() <= 10;
    }

    // Check recipient number
    public String checkRecipientCell() {

        if (recipient.matches("^\\+27\\d{9}$")) {
            return "Cell phone number successfully captured.";
        } else {
            return "Cell phone number incorrectly formatted or does not contain international code.";
        }
    }

    // Create Message Hash
    public String createMessageHash() {

        String[] words = messageText.split(" ");

        String firstWord = words[0].toUpperCase();
        String lastWord = words[words.length - 1].toUpperCase();

        return messageNumber + ":" +
                messageID.substring(0, 2) +
                ":" + firstWord + lastWord;
    }

    // Send / Store / Disregard
    public String SentMessage(int option) {

        switch (option) {

            case 1 -> {
                sentMessages.add(messageText);
                return "Message successfully sent.";
        }

            case 2 -> {
                storeMessage();
                return "Message successfully stored.";
        }

            case 3 -> {
                return "Message disregarded.";
        }

            default -> {
                return "Invalid option.";
        }
        }
    }

    // Store Message
    public void storeMessage() {
        sentMessages.add(messageText);
    }

    // Print all messages
    public static String printMessages() {

        if (sentMessages.isEmpty()) {
            return "No messages sent.";
        }

        String output = "";

        for (String msg : sentMessages) {
            output += msg + "\n";
        }

        return output;
    }

    // Return total messages
    public static int returnTotalMessages() {
        return sentMessages.size();
    }
}
