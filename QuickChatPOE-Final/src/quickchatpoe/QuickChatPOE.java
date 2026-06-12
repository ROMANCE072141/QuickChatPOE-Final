package quickchatpoe;

import java.util.Scanner;
import java.io.FileReader;

public class QuickChatPOE {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.println("Welcome to QuickChat.");

        System.out.print("How many messages would you like to send? ");
        int totalMessages = input.nextInt();

        input.nextLine();

        for (int i = 0; i < totalMessages; i++) {

            System.out.println("\nMessage " + (i + 1));

            System.out.print("Enter recipient number: ");
            String recipient = input.nextLine();

            System.out.print("Enter your message: ");
            String messageText = input.nextLine();

            Message msg = new Message(recipient, messageText);
            
            msg.createMessageHash();
            
            MessageManager.addMessage(msg, messageText);

            System.out.println(msg.checkRecipientCell());

            System.out.println(msg.checkMessageLength());

            if (msg.checkMessageID()) {

                System.out.println("Message ID created successfully.");
            }

            System.out.println("Message Hash: "
                    + msg.createMessageHash());

            System.out.println(msg.printMessage());
            
            System.out.println("""
Choose an option:
1) Send Message
2) Disregard Message
3) Store Message
""");

int choice = input.nextInt();
input.nextLine();

switch(choice) {

    case 1:

        MessageManager.addMessage(msg, "sent");

        System.out.println("Message successfully sent.");
        break;

    case 2:

        MessageManager.addMessage(msg, "disregard");

        System.out.println("Message disregarded.");
        break;

    case 3:

        MessageManager.addMessage(msg, "stored");

        System.out.println("Message successfully stored.");
        break;

    default:

        System.out.println("Invalid option.");
}
        }

        System.out.println("\nTotal messages sent: "
        + Message.returnTotalMessages());

boolean running = true;

while (running) {

    System.out.println("\nMain Menu");
    System.out.println("1) Send Messages");
    System.out.println("2) Show recently sent messages");
    System.out.println("3) Quit");
    System.out.println("4) Stored Message");

    int menuChoice = input.nextInt();
    input.nextLine();

    switch(menuChoice) {

        case 1:

            System.out.println("Messages already processed.");
            break;

        case 2:

            System.out.println("Sent Message:");
            
            for(String msg : MessageManager.sentMessages){
                System.out.println(msg);
            }
            
            break;

        case 3:

            System.out.println("Goodbye!");
            running = false;
            break;
            
        case 4:

    System.out.println("\nStored Messages Menu");
    System.out.println("1. Display Longest Message");
    System.out.println("2. Search Message ID");
    System.out.println("3. Search Recipient");
    System.out.println("4. Delete by Hash");
    System.out.println("5. Display Report");
    System.out.println("6. Display JSON Messages");

    int storedChoice = input.nextInt();
    input.nextLine();

    switch(storedChoice) {

        case 1:
            System.out.println("Longest Message:");
            System.out.println(MessageManager.longestMessage());
            break;

        case 2:
            System.out.print("Enter Message ID: ");
            String id = input.nextLine();
            MessageManager.searchMessageID(id);
            break;

        case 3:
            System.out.print("Enter Recipient: ");
            String recipient = input.nextLine();
            MessageManager.searchRecipient(recipient);
            break;

        case 4:
            System.out.print("Enter Message Hash: ");
            String hash = input.nextLine();
            MessageManager.deleteByHash(hash);
            break;

        case 5:
            MessageManager.displayReport();
            break;
            
        case 6:

    try {
        FileReader reader = new FileReader("messages.json");

        int ch;

        System.out.println("\nContents of messages.json:\n");

        while ((ch = reader.read()) != -1) {
            System.out.print((char) ch);
        }

        reader.close();

    } catch (Exception e) {
        System.out.println("Error reading file.");
    }

    break;    

        default:
            System.out.println("Invalid option.");
    }
    }
}
    }
}
    
