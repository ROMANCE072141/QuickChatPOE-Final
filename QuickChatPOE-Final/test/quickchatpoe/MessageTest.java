package quickchatpoe;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MessageTest {


@Test
public void testCheckRecipientCellValid() {

    Message msg =
            new Message("+27831234567",
                    "Did you get the cake?");

    assertEquals(
            "Cell phone number successfully captured.",
            msg.checkRecipientCell());
}

@Test
public void testCheckRecipientCellInvalid() {

    Message msg =
            new Message("0831234567",
                    "Did you get the cake?");

    assertEquals(
            "Cell phone number is incorrectly formatted.",
            msg.checkRecipientCell());
}

@Test
public void testCheckMessageLength() {

    Message msg =
            new Message("+27831234567",
                    "Hello");

    assertEquals(
            "Message ready to send.",
            msg.checkMessageLength());
}

@Test
public void testCreateMessageHash() {

    Message msg =
            new Message("+27831234567",
                    "Did you get the cake?");

    String hash = msg.createMessageHash();

    assertNotNull(hash);
}

@Test
public void testMessageIDExists() {

    Message msg =
            new Message("+27831234567",
                    "Hello");

    assertNotNull(msg.getMessageID());
}


}