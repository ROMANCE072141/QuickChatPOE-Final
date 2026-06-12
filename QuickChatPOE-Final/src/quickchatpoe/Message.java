package quickchatpoe;

import java.util.Random;

public class Message {

    private String messageID;
    private String recipient;
    private String message;
    private String messageHash;

    private static int totalMessages = 0;

    // Constructor
    public Message(String recipient, String message) {

        this.recipient = recipient;
        this.message = message;

        Random random = new Random();

        long id = 1000000000L +
                (long)(random.nextDouble() * 9000000000L);

        messageID = String.valueOf(id);

        totalMessages++;
    }

    // Check Message ID
    public boolean checkMessageID() {

        return messageID.length() <= 10;
    }

    // Check Recipient Cell
    public String checkRecipientCell() {

        if (recipient.startsWith("+")
                && recipient.length() <= 13) {

            return "Cell phone number successfully captured.";
        }

        return "Cell phone number is incorrectly formatted.";
    }

    // Check Message Length
    public String checkMessageLength() {

        if (message.length() <= 250) {

            return "Message ready to send.";
        }

        int excess = message.length() - 250;

        return "Message exceeds 250 characters by "
                + excess;
    }

    // Create Message Hash
    public String createMessageHash() {

        String firstTwo = messageID.substring(0, 2);

        String[] words = message.split(" ");

        String firstWord = words[0];
        String lastWord = words[words.length - 1];

        messageHash = (firstTwo + ":" +
                totalMessages + ":" +
                firstWord + lastWord).toUpperCase();

        return messageHash;
    }

    // Print Message Details
    public String printMessage() {

        return "\nMessage ID: " + messageID
                + "\nMessage Hash: " + messageHash
                + "\nRecipient: " + recipient
                + "\nMessage: " + message;
    }

    // Return Total Messages
    public static int returnTotalMessages() {
        return totalMessages;
    }
    
    public String getMessageID() {
        return messageID;
    }
    
    public String getRecipient() {
        return recipient;
    }
    
    public String getMessage() {
        return message;
    }
    
    public String getMessageHash() {
        return messageHash;
    }
    
}