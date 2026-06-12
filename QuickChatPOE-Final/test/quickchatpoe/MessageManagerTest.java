package quickchatpoe;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MessageManagerTest {

    @Test
    public void testLongestMessage() {

        MessageManager.allMessages.clear();

        Message m1 = new Message("+27123456789", "Hi");
        Message m2 = new Message("+27123456789",
                "This is the longest message");

        MessageManager.allMessages.add(m1);
        MessageManager.allMessages.add(m2);

        assertEquals("This is the longest message",
                MessageManager.longestMessage());
    }

    @Test
    public void testAddMessage() {

        MessageManager.allMessages.clear();

        Message msg = new Message("+27123456789",
                "Test Message");

        msg.createMessageHash();

        MessageManager.addMessage(msg, "sent");

        assertTrue(
                MessageManager.sentMessages.contains(
                        "Test Message"));
    }

    @Test
    public void testMessageIDLength() {

        Message msg = new Message("+27123456789",
                "Hello");

        assertTrue(msg.checkMessageID());
    }

    @Test
    public void testRecipientValidation() {

        Message msg = new Message("+27123456789",
                "Hello");

        assertEquals(
                "Cell phone number successfully captured.",
                msg.checkRecipientCell());
    }

    @Test
    public void testMessageLength() {

        Message msg = new Message("+27123456789",
                "Short message");

        assertEquals(
                "Message ready to send.",
                msg.checkMessageLength());
    }
}