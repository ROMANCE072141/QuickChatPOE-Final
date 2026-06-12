package quickchatpoe;

import java.util.ArrayList;

public class MessageManager {

    public static ArrayList<String> sentMessages = new ArrayList<>();
    public static ArrayList<String> disregardedMessages = new ArrayList<>();
    public static ArrayList<String> storedMessages = new ArrayList<>();

    public static ArrayList<String> messageHashes = new ArrayList<>();
    public static ArrayList<String> messageIDs = new ArrayList<>();

    public static ArrayList<Message> allMessages = new ArrayList<>();

    public static void addMessage(Message msg, String flag) {

        allMessages.add(msg);
        
        messageHashes.add(msg.getMessageHash());
        messageIDs.add(msg.getMessageID());

        if(flag.equalsIgnoreCase("sent")) {
            sentMessages.add(msg.getMessage());
        }
        else if(flag.equalsIgnoreCase("stored")) {
            storedMessages.add(msg.getMessage());
        }
        else if(flag.equalsIgnoreCase("disregard")) {
            disregardedMessages.add(msg.getMessage());
        }
    }

    public static String longestMessage() {

        String longest = "";

        for(Message msg : allMessages) {

            if(msg.getMessage().length() > longest.length()) {
                longest = msg.getMessage();
            }
        }

        return longest;
    }
    
    public static void searchMessageID(String id) {

    for(Message msg : allMessages) {

        if(msg.getMessageID().equals(id)) {

            System.out.println("Recipient: "
                    + msg.getRecipient());

            System.out.println("Message: "
                    + msg.getMessage());

            return;
        }
    }

    System.out.println("Message ID not found.");
}

public static void searchRecipient(String recipient) {

    boolean found = false;

    for(Message msg : allMessages) {

        if(msg.getRecipient().equals(recipient)) {

            System.out.println(msg.getMessage());

            found = true;
        }
    }

    if(!found) {

        System.out.println("No messages found.");
    }
}

public static void displayReport() {

    for(Message msg : allMessages) {

        System.out.println("Message ID: "
                + msg.getMessageID());

        System.out.println("Message Hash: "
                + msg.getMessageHash());

        System.out.println("Recipient: "
                + msg.getRecipient());

        System.out.println("Message: "
                + msg.getMessage());
    }
}

public static void deleteByHash(String hash) {

    for(int i = 0; i < allMessages.size(); i++) {
        
        if(allMessages.get(i).getMessageHash().trim().equalsIgnoreCase(hash.trim())){

            allMessages.remove(i);

            System.out.println("Message deleted.");

            return;
        }
    }

    System.out.println("Hash not found.");
}
}